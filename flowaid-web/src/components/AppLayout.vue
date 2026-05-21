<script setup lang="ts">
import Toolbar from './Toolbar.vue'
import FileTree from './FileTree.vue'
import CodeEditor from './CodeEditor.vue'
import ActivityBar from './ActivityBar.vue'
import CompileStatusPanel from './CompileStatusPanel.vue'
import GraphView from './graph/GraphView.vue'
import { useCompilerStore } from '../stores/compiler'

const compilerStore = useCompilerStore()
</script>

<template>
  <div class="app-layout">
    <Toolbar />
    <div class="app-layout__body">
      <ActivityBar />
      <aside class="app-layout__sidebar">
        <FileTree v-if="compilerStore.sidebarView === 'files'" />
        <CompileStatusPanel v-else-if="compilerStore.sidebarView === 'compile'" />
      </aside>
      <div class="app-layout__desk">
        <!-- 图形视图模式 -->
        <GraphView v-if="compilerStore.graphViewEnabled" />
        <!-- 编辑器模式 -->
        <main v-else class="app-layout__editor">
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
  grid-template-columns: 48px var(--sidebar-width) 1fr;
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
  background: transparent;
}
</style>
