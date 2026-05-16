const fs = require('fs');
const path = require('path');
const os = require('os');
const {
  FlowaidCliConfigNotFoundError,
  FlowaidCliConfigParseError
} = require('./errors');

function getDefaultConfigDir() {
  const platform = os.platform();
  if (platform === 'win32') {
    return path.join(process.env.APPDATA || path.join(os.homedir(), 'AppData', 'Roaming'), 'flowaid');
  }
  const xdgConfig = process.env.XDG_CONFIG_HOME || path.join(os.homedir(), '.config');
  return path.join(xdgConfig, 'flowaid');
}

function getDefaultStateDir() {
  const platform = os.platform();
  if (platform === 'win32') {
    return path.join(process.env.LOCALAPPDATA || path.join(os.homedir(), 'AppData', 'Local'), 'flowaid');
  }
  const xdgState = process.env.XDG_STATE_HOME || path.join(os.homedir(), '.local', 'state');
  return path.join(xdgState, 'flowaid');
}

function resolveConfigPath(options = {}) {
  const { configPath, cwd = process.cwd() } = options;

  if (configPath) {
    const resolved = path.resolve(cwd, configPath);
    if (fs.existsSync(resolved)) return resolved;
  }

  const localPath = path.join(cwd, 'flowaid.json');
  if (fs.existsSync(localPath)) return localPath;

  const defaultPath = path.join(getDefaultConfigDir(), 'flowaid.json');
  if (fs.existsSync(defaultPath)) return defaultPath;

  const searchedPaths = [
    configPath ? path.resolve(cwd, configPath) : null,
    localPath,
    defaultPath
  ].filter(Boolean);

  throw new FlowaidCliConfigNotFoundError(
    `flowaid.json not found\n  Searched: ${searchedPaths.join('\n             ')}`,
    searchedPaths
  );
}

function loadConfig(options = {}) {
  const foundPath = resolveConfigPath(options);
  try {
    const raw = fs.readFileSync(foundPath, 'utf-8');
    const config = JSON.parse(raw);

    if (!config.server || !config.server.jarPath) {
      throw new FlowaidCliConfigParseError(
        'flowaid.json must contain "server.jarPath"',
        foundPath
      );
    }

    return {
      ...config,
      server: Object.assign({ port: 8080 }, config.server, {
        jarPath: path.resolve(path.dirname(foundPath), config.server.jarPath)
      })
    };
  } catch (err) {
    if (err instanceof FlowaidCliConfigParseError) throw err;
    throw new FlowaidCliConfigParseError(
      `Invalid JSON syntax in ${foundPath}: ${err.message}`,
      foundPath
    );
  }
}

module.exports = {
  resolveConfigPath,
  loadConfig,
  getDefaultConfigDir,
  getDefaultStateDir
};
