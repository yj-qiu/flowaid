const fs = require('fs');
const path = require('path');
const os = require('os');
const { spawn } = require('child_process');
const http = require('http');
const { getDefaultStateDir } = require('./config-loader');
const {
  FlowaidCliPortInUseError,
  FlowaidCliJarNotFoundError,
  FlowaidCliStartTimeoutError,
  FlowaidCliServerNotRunningError
} = require('./errors');

const GRACEFUL_TIMEOUT = 10000;

function getStateDir() {
  const stateDir = getDefaultStateDir();
  fs.mkdirSync(stateDir, { recursive: true });
  return stateDir;
}

function getServerInfoFilePath() {
  return path.join(getStateDir(), 'server.json');
}

function getLogDir() {
  const logDir = path.join(getStateDir(), 'logs');
  fs.mkdirSync(logDir, { recursive: true });
  return logDir;
}

function checkPort(port) {
  return new Promise((resolve) => {
    const server = require('net').createServer();
    server.once('error', () => resolve(false));
    server.once('listening', () => {
      server.close();
      resolve(true);
    });
    server.listen(port, 'localhost');
  });
}

function waitForHealth(url, timeout) {
  const startTime = Date.now();
  let lastLog = 0;
  let resolved = false;
  return new Promise((resolve, reject) => {
    function poll() {
      if (resolved) return;
      const elapsed = (Date.now() - startTime) / 1000;
      if (elapsed >= timeout) {
        console.log('  \u2716 等待超时，服务未能按时就绪');
        reject(new Error('timeout'));
        return;
      }

      const seconds = Math.floor(elapsed);
      if (seconds > lastLog) {
        lastLog = seconds;
        const dots = '.'.repeat(Math.min(seconds, 20));
        process.stdout.write(`  \u231B 等待服务就绪... (${seconds}s)${dots}\r`);
      }

      const req = http.get(url, (res) => {
        if (res.statusCode >= 200 && res.statusCode < 400) {
          resolved = true;
          resolve();
        } else {
          setTimeout(poll, 1000);
        }
      });
      req.on('error', () => {
        if (!resolved) setTimeout(poll, 1000);
      });
      req.setTimeout(3000, () => {
        req.destroy();
        if (!resolved) setTimeout(poll, 1000);
      });
    }
    poll();
  });
}

function loadServerInfo() {
  const infoFile = getServerInfoFilePath();
  try {
    if (fs.existsSync(infoFile)) {
      return JSON.parse(fs.readFileSync(infoFile, 'utf-8'));
    }
  } catch { /* ignore */ }
  return null;
}

function saveServerInfo(pid, port) {
  const dir = path.dirname(getServerInfoFilePath());
  fs.mkdirSync(dir, { recursive: true });
  fs.writeFileSync(getServerInfoFilePath(), JSON.stringify({ pid, port }), 'utf-8');
}

function clearServerInfo() {
  const infoFile = getServerInfoFilePath();
  try {
    if (fs.existsSync(infoFile)) fs.unlinkSync(infoFile);
  } catch { /* ignore */ }
}

function isProcessRunning(pid) {
  try {
    if (os.platform() === 'win32') {
      const result = require('child_process').execSync(
        `tasklist /FI "PID eq ${pid}" /NH`,
        { encoding: 'utf-8', stdio: ['pipe', 'pipe', 'ignore'] }
      );
      return result.includes(String(pid));
    }
    return process.kill(pid, 0);
  } catch {
    return false;
  }
}

function waitForProcessExit(pid, timeout) {
  const startTime = Date.now();
  return new Promise((resolve) => {
    function poll() {
      if (!isProcessRunning(pid)) {
        resolve(true);
        return;
      }
      if (Date.now() - startTime >= timeout) {
        resolve(false);
        return;
      }
      setTimeout(poll, 200);
    }
    poll();
  });
}

async function start(options) {
  const { jarPath, port = 8080, javaOpts = '', timeout = 30, debug = false } = options;

  if (!fs.existsSync(jarPath)) {
    throw new FlowaidCliJarNotFoundError(jarPath);
  }

  const portAvailable = await checkPort(port);
  if (!portAvailable) {
    throw new FlowaidCliPortInUseError(port);
  }

  console.log('正在启动 flowaid-server...');
  console.log('');

  const logDir = getLogDir();
  const logFile = path.join(logDir, 'server.log');
  const errLogFile = path.join(logDir, 'server-error.log');

  console.log(`  JAR: ${jarPath}`);
  console.log(`  端口: ${port}`);
  console.log(`  日志: ${logFile}`);
  if (debug) console.log('  调试模式: 日志将同时输出到控制台');
  console.log(`  健康检查: http://localhost:${port}/actuator/health`);
  console.log('');

  const args = ['-jar', jarPath, `--server.port=${port}`];
  if (javaOpts) {
    args.unshift(...javaOpts.split(/\s+/).filter(Boolean));
  }

  let child;
  if (debug) {
    const outStream = fs.createWriteStream(logFile, { flags: 'a' });
    const errStream = fs.createWriteStream(errLogFile, { flags: 'a' });
    child = spawn('java', args, {
      stdio: ['ignore', 'pipe', 'pipe'],
      detached: false
    });
    child.stdout.pipe(outStream);
    child.stdout.pipe(process.stdout);
    child.stderr.pipe(errStream);
    child.stderr.pipe(process.stderr);
  } else {
    const outLog = fs.openSync(logFile, 'a');
    const errLog = fs.openSync(errLogFile, 'a');
    child = spawn('java', args, {
      stdio: ['ignore', outLog, errLog],
      detached: false
    });
  }

  const healthUrl = `http://localhost:${port}/actuator/health`;

  try {
    await waitForHealth(healthUrl, timeout);
    saveServerInfo(child.pid, port);
    return {
      pid: child.pid,
      port,
      url: `http://localhost:${port}`
    };
  } catch {
    child.kill('SIGKILL');
    if (typeof outLog !== 'undefined') {
      fs.closeSync(outLog);
      fs.closeSync(errLog);
    }
    throw new FlowaidCliStartTimeoutError(timeout, path.join(logDir, 'server.log'));
  }
}

async function stop() {
  const info = loadServerInfo();
  if (!info) {
    throw new FlowaidCliServerNotRunningError();
  }

  if (!isProcessRunning(info.pid)) {
    clearServerInfo();
    return true;
  }

  const { pid, port } = info;
  console.log(`正在停止 flowaid-server (PID ${pid})...`);

  try {
    if (os.platform() === 'win32') {
      require('child_process').execSync(`taskkill /PID ${pid} /T`, {
        stdio: 'ignore'
      });
    } else {
      process.kill(pid, 'SIGTERM');
    }

    const exited = await waitForProcessExit(pid, GRACEFUL_TIMEOUT);
    if (exited) {
      console.log('  服务已正常停止');
    } else {
      console.log(`  等待超时 (${GRACEFUL_TIMEOUT / 1000}s)，强制执行...`);
      if (os.platform() === 'win32') {
        require('child_process').execSync(`taskkill /PID ${pid} /T /F`, {
          stdio: 'ignore'
        });
      } else {
        process.kill(pid, 'SIGKILL');
      }
    }
  } catch { /* process already stopped */ }

  clearServerInfo();
  return true;
}

async function status() {
  const info = loadServerInfo();
  if (!info || !isProcessRunning(info.pid)) {
    if (info) clearServerInfo();
    return { running: false };
  }

  return {
    running: true,
    pid: info.pid,
    port: info.port,
    url: `http://localhost:${info.port}`
  };
}

module.exports = { start, stop, status };
