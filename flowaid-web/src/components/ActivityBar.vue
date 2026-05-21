<script setup lang="ts">
import { Files, Info, LayoutGrid } from 'lucide-vue-next'
import { useCompilerStore } from '../stores/compiler'

const store = useCompilerStore()

const items = [
  { id: 'files' as const, icon: Files, label: '文件' },
  { id: 'compile' as const, icon: Info, label: '编译状态' },
  { id: 'graph' as const, icon: LayoutGrid, label: '图形视图' }
]

function switchView(id: 'files' | 'compile' | 'graph') {
  if (id === 'graph') {
    store.graphViewEnabled = true
  } else {
    store.sidebarView = id
    store.graphViewEnabled = false
  }
}
</script>

<template>
  <div class="activity-bar">
    <div class="activity-bar__top">
      <button
        v-for="item in items"
        :key="item.id"
        class="activity-bar__item"
        :class="{ 'activity-bar__item--active': item.id === 'graph' ? store.graphViewEnabled : store.sidebarView === item.id }"
        :title="item.label"
        @click="switchView(item.id)"
      >
        <component :is="item.icon" :size="20" />
      </button>
    </div>
  </div>
</template>

<style scoped>
.activity-bar {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 48px;
  background: var(--bg-sidebar);
  border-right: 1px solid var(--border);
  flex-shrink: 0;
  padding-top: 4px;
}

.activity-bar__top {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2px;
}

.activity-bar__item {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 40px;
  height: 40px;
  background: transparent;
  border: none;
  color: var(--text-muted);
  cursor: pointer;
  border-radius: var(--radius);
  border-left: 2px solid transparent;
}

.activity-bar__item:hover {
  color: var(--text-primary);
  background: var(--bg-hover);
}

.activity-bar__item--active {
  color: var(--accent);
  border-left-color: var(--accent);
}
</style>
