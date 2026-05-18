#!/usr/bin/env node

const path = require('path');
const { Command } = require('commander');
const { loadConfig } = require('./manager/config-loader');
const serverManager = require('./manager/server-manager');
const projectInitializer = require('./manager/project-initializer');
const { FlowaidCliError } = require('./manager/errors');

const program = new Command();

program
  .name('flowaid')
  .description('Flowaid - AI-aided Business Process Modeling Tool')
  .version('0.1.0');

program
  .command('init <name>')
  .description('Create a new Flowaid project')
  .option('--target <dir>', 'Target directory')
  .action(async (name, options) => {
    try {
      const result = projectInitializer.init(name, { targetDir: options.target });
      for (const file of result.files) {
        const relativePath = file.replace(result.path, '').replace(/^[\\/]/, '');
        console.log(`  Created: ${path.basename(result.path)}/${relativePath}`);
      }
    } catch (err) {
      handleError(err);
    }
  });

const server = program
  .command('server')
  .description('Manage the flowaid-server process');

server
  .command('start')
  .description('Start the flowaid-server')
  .option('--config <path>', 'Path to flowaid.json')
  .option('--port <port>', 'Server port', parseInt)
  .option('--debug', 'Output server logs to the console')
  .action(async (options) => {
    try {
      const config = loadConfig({ configPath: options.config });
      const result = await serverManager.start({
        jarPath: config.server.jarPath,
        port: options.port || config.server.port || 8080,
        debug: options.debug || false
      });
      console.log(`Server started on ${result.url} (PID ${result.pid})`);
    } catch (err) {
      handleError(err);
    }
  });

server
  .command('stop')
  .description('Stop the flowaid-server')
  .action(async () => {
    try {
      await serverManager.stop();
      console.log('Server stopped');
    } catch (err) {
      handleError(err);
    }
  });

server
  .command('status')
  .description('Check the flowaid-server status')
  .action(async () => {
    try {
      const state = await serverManager.status();
      if (state.running) {
        console.log(`Server is running (PID ${state.pid})`);
        console.log(`  URL: ${state.url}`);
      } else {
        console.log('Server is not running');
      }
    } catch (err) {
      handleError(err);
    }
  });

function handleError(err) {
  if (err instanceof FlowaidCliError) {
    console.error(`Error: ${err.message}`);
    if (err.suggestion) {
      console.error(`  Suggestion: ${err.suggestion}`);
    }
  } else {
    console.error(`Unexpected error: ${err.message}`);
  }
  process.exit(1);
}

process.on('SIGINT', async () => {
  console.log('\n正在关闭...');
  try {
    await serverManager.stop();
  } catch {
    // server may not be running, ignore
  }
  process.exit(0);
});

program.parse(process.argv);
