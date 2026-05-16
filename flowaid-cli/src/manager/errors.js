class FlowaidCliError extends Error {
  constructor(message, options = {}) {
    super(message);
    this.name = 'FlowaidCliError';
    this.suggestion = options.suggestion || '';
    this.code = options.code || 'FLOWAID_CLI_ERROR';
  }
}

class FlowaidCliConfigNotFoundError extends FlowaidCliError {
  constructor(message, searchedPaths) {
    super(message, {
      suggestion: 'Create one with "flowaid init", or specify --config',
      code: 'CONFIG_NOT_FOUND'
    });
    this.name = 'FlowaidCliConfigNotFoundError';
    this.searchedPaths = searchedPaths || [];
  }
}

class FlowaidCliConfigParseError extends FlowaidCliError {
  constructor(message, filePath) {
    super(message, {
      suggestion: `Check the file at ${filePath} for JSON syntax errors`,
      code: 'CONFIG_PARSE_ERROR'
    });
    this.name = 'FlowaidCliConfigParseError';
    this.filePath = filePath;
  }
}

class FlowaidCliPortInUseError extends FlowaidCliError {
  constructor(port, pid) {
    super(`Port ${port} is already in use${pid ? ` by PID ${pid}` : ''}`, {
      suggestion: `Use a different port with --port, or stop the existing process`,
      code: 'PORT_IN_USE'
    });
    this.name = 'FlowaidCliPortInUseError';
    this.port = port;
    this.pid = pid;
  }
}

class FlowaidCliJarNotFoundError extends FlowaidCliError {
  constructor(jarPath) {
    super(`flowaid-server.jar not found at ${jarPath}`, {
      suggestion: 'Run "mvn package" first in the server project, or check jarPath in flowaid.json',
      code: 'JAR_NOT_FOUND'
    });
    this.name = 'FlowaidCliJarNotFoundError';
    this.jarPath = jarPath;
  }
}

class FlowaidCliStartTimeoutError extends FlowaidCliError {
  constructor(timeout, logPath) {
    super(`Server did not start within ${timeout} seconds`, {
      suggestion: `Check the logs at ${logPath} for details. Ensure database path in application.yaml is correct.`,
      code: 'START_TIMEOUT'
    });
    this.name = 'FlowaidCliStartTimeoutError';
    this.timeout = timeout;
    this.logPath = logPath;
  }
}

class FlowaidCliServerNotRunningError extends FlowaidCliError {
  constructor() {
    super('Server is not running', {
      suggestion: 'Start the server first with "flowaid server start"',
      code: 'SERVER_NOT_RUNNING'
    });
    this.name = 'FlowaidCliServerNotRunningError';
  }
}

class FlowaidCliProjectExistsError extends FlowaidCliError {
  constructor(targetDir) {
    super(`Project directory already exists at ${targetDir}`, {
      suggestion: 'Use a different name, or remove the existing directory',
      code: 'PROJECT_EXISTS'
    });
    this.name = 'FlowaidCliProjectExistsError';
    this.targetDir = targetDir;
  }
}

module.exports = {
  FlowaidCliError,
  FlowaidCliConfigNotFoundError,
  FlowaidCliConfigParseError,
  FlowaidCliPortInUseError,
  FlowaidCliJarNotFoundError,
  FlowaidCliStartTimeoutError,
  FlowaidCliServerNotRunningError,
  FlowaidCliProjectExistsError
};
