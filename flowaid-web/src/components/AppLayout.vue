<script setup lang="ts">
import Toolbar from './Toolbar.vue'
import FileTree from './FileTree.vue'
import CodeEditor from './CodeEditor.vue'
</script>

<template>
  <div class="app-layout">
    <Toolbar />
    <div class="app-layout__body">
      <aside class="app-layout__sidebar">
        <FileTree />
      </aside>
      <div class="app-layout__desk">
        <main class="app-layout__editor">
          <CodeEditor />
        </main>
      </div>
    </div>
  </div>
</template>

<style scoped>
.app-layout {
  display: grid;
  grid-template-rows: auto 1fr;
  height: 100vh;
  background: var(--bg-desktop);
}

.app-layout__body {
  display: grid;
  grid-template-columns: var(--sidebar-width) 1fr;
  overflow: hidden;
}

.app-layout__sidebar {
  overflow: hidden;
}

.app-layout__desk {
  overflow: hidden;
  background: var(--bg-desktop);
  display: flex;
  padding: 8px;
}

.app-layout__editor {
  flex: 1;
  overflow: hidden;
}
</style>
