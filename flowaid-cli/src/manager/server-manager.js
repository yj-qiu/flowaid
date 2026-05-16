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
    server.listen(port, '127.0.0.1');
  });
}

function waitForHealth(url, timeout) {
  const startTime = Date.now();
  return new Promise((resolve, reject) => {
    function poll() {
      const elapsed = (Date.now() - startTime) / 1000;
      if (elapsed >= timeout) {
        reject(new Error('timeout'));
        return;
      }

      const req = http.get(url, (res) => {
        if (res.statusCode >= 200 && res.statusCode < 400) {
          resolve();
        } else {
          setTimeout(poll, 1000);
        }
      });
      req.on('error', () => setTimeout(poll, 1000));
      req.setTimeout(3000, () => {
        req.destroy();
        setTimeout(poll, 1000);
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

async function start(options) {
  const { jarPath, port = 8080, javaOpts = '', timeout = 30 } = options;

  if (!fs.existsSync(jarPath)) {
    throw new FlowaidCliJarNotFoundError(jarPath);
  }

  const portAvailable = await checkPort(port);
  if (!portAvailable) {
    throw new FlowaidCliPortInUseError(port);
  }

  const logDir = getLogDir();
  const outLog = fs.openSync(path.join(logDir, 'server.log'), 'a');
  const errLog = fs.openSync(path.join(logDir, 'server-error.log'), 'a');

  const args = ['-jar', jarPath, `--server.port=${port}`];
  if (javaOpts) {
    args.unshift(...javaOpts.split(/\s+/).filter(Boolean));
  }

  const child = spawn('java', args, {
    stdio: ['ignore', outLog, errLog],
    detached: false
  });

  const healthUrl = `http://127.0.0.1:${port}/api/swagger-ui/index.html`;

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
    fs.closeSync(outLog);
    fs.closeSync(errLog);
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

  try {
    if (os.platform() === 'win32') {
      require('child_process').execSync(`taskkill /PID ${info.pid} /T /F`, {
        stdio: 'ignore'
      });
    } else {
      process.kill(info.pid, 'SIGTERM');
      await new Promise((resolve) => setTimeout(resolve, 5000));
      if (isProcessRunning(info.pid)) {
        process.kill(info.pid, 'SIGKILL');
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
