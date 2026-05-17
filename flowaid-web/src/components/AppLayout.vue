<script setup lang="ts">
import Toolbar from './Toolbar.vue'
import FileTree from './FileTree.vue'
import CodeEditor from './CodeEditor.vue'
</script>

<template>
  <div class="app-layout">
    <Toolbar />
    <div class="app-layout__main">
      <aside class="app-layout__sidebar">
        <FileTree />
      </aside>
      <main class="app-layout__editor">
        <CodeEditor />
      </main>
    </div>
  </div>
</template>

<style scoped>
.app-layout {
  display: grid;
  grid-template-rows: auto 1fr;
  height: 100vh;
  background: var(--bg-primary);
}

.app-layout__main {
  display: grid;
  grid-template-columns: var(--sidebar-width) 1fr;
  overflow: hidden;
}

.app-layout__sidebar {
  overflow: hidden;
}

.app-layout__editor {
  overflow: hidden;
}
</style>
