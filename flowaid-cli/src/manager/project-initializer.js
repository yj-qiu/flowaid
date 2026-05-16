const fs = require('fs');
const path = require('path');
const { FlowaidCliProjectExistsError } = require('./errors');

function init(projectName, options = {}) {
  const targetDir = path.resolve(options.targetDir || projectName);

  if (fs.existsSync(targetDir)) {
    throw new FlowaidCliProjectExistsError(targetDir);
  }

  const createdFiles = [];

  const dirs = [
    path.join(targetDir, '.flowaid'),
    path.join(targetDir, 'src', 'main', 'fld')
  ];

  for (const dir of dirs) {
    fs.mkdirSync(dir, { recursive: true });
  }

  const flowaidJson = JSON.stringify({ name: projectName }, null, 2);
  fs.writeFileSync(path.join(targetDir, 'flowaid.json'), flowaidJson, 'utf-8');
  createdFiles.push(path.join(targetDir, 'flowaid.json'));

  fs.writeFileSync(path.join(targetDir, '.flowaid', '.gitkeep'), '', 'utf-8');
  createdFiles.push(path.join(targetDir, '.flowaid', '.gitkeep'));

  const helloFld = `module com.example\n\nentity HelloWorld {\n    id: Long (key, auto)\n    name: String (required)\n    createdAt: LocalDateTime (auto)\n}\n`;
  fs.writeFileSync(path.join(targetDir, 'src', 'main', 'fld', 'hello.fld'), helloFld, 'utf-8');
  createdFiles.push(path.join(targetDir, 'src', 'main', 'fld', 'hello.fld'));

  const gitignore = `.flowaid/\n*.class\n*.jar\ntarget/\nbuild/\n.idea/\n*.iml\n.vscode/\nnode_modules/\n`;
  fs.writeFileSync(path.join(targetDir, '.gitignore'), gitignore, 'utf-8');
  createdFiles.push(path.join(targetDir, '.gitignore'));

  const readme = `# ${projectName}\n\nA Flowaid project.\n\n## Getting Started\n\n1. Run \`flowaid server start\` to start the server\n2. Start editing .fld files in src/main/fld/\n3. Compile with \`flowaid compile\`\n`;
  fs.writeFileSync(path.join(targetDir, 'README.md'), readme, 'utf-8');
  createdFiles.push(path.join(targetDir, 'README.md'));

  return { path: targetDir, files: createdFiles };
}

module.exports = { init };
