<script setup lang="ts">
import { computed } from 'vue'
import { FolderOpen, Folder, File } from 'lucide-vue-next'
import { useFileTreeStore } from '../stores/fileTree'
import type { TreeNode } from '../api/filesystem'

const props = defineProps<{
  node: TreeNode
}>()

withDefaults(defineProps<{
  depth?: number
}>(), { depth: 0 })

const store = useFileTreeStore()

const isExpanded = computed(() => store.expandedPaths.has(props.node.path))
const isSelected = computed(() => store.selectedPath === props.node.path)

function onClick() {
  if (props.node.type === 'directory') {
    store.toggleExpand(props.node.path)
  } else {
    store.select(props.node.path)
  }
}

function onContextMenu(e: MouseEvent) {
  e.preventDefault()
  store.select(props.node.path)
}
</script>

<template>
  <div class="tree-item">
    <div
      class="tree-item__row"
      :class="{ 'tree-item__row--selected': isSelected }"
      :style="{ paddingLeft: `${12 + depth * 16}px` }"
      @click="onClick"
      @contextmenu="onContextMenu"
    >
      <span v-if="node.type === 'directory'" class="tree-item__arrow" :class="{ expanded: isExpanded }">
        ▸
      </span>
      <span v-else class="tree-item__spacer"></span>

      <FolderOpen v-if="node.type === 'directory' && isExpanded" :size="14" class="tree-item__icon folder-open" />
      <Folder v-else-if="node.type === 'directory'" :size="14" class="tree-item__icon folder" />
      <File v-else :size="14" class="tree-item__icon file" />

      <span class="tree-item__name">{{ node.name }}</span>
    </div>
    <div v-if="node.type === 'directory' && isExpanded && node.children" class="tree-item__children">
      <TreeItem
        v-for="child in node.children"
        :key="child.path"
        :node="child"
        :depth="depth + 1"
      />
    </div>
  </div>
</template>

<style scoped>
.tree-item__row {
  display: flex;
  align-items: center;
  gap: 4px;
  height: 28px;
  cursor: pointer;
  user-select: none;
  white-space: nowrap;
}

.tree-item__row:hover {
  background: var(--bg-hover);
}

.tree-item__row--selected {
  background: var(--accent) !important;
  color: #fff;
}

.tree-item__arrow {
  display: inline-block;
  width: 12px;
  font-size: 10px;
  color: var(--text-muted);
  transition: transform 150ms;
  flex-shrink: 0;
  text-align: center;
}

.tree-item__arrow.expanded {
  transform: rotate(90deg);
}

.tree-item__spacer {
  width: 12px;
  flex-shrink: 0;
}

.tree-item__icon {
  flex-shrink: 0;
}

.folder {
  color: var(--yellow);
}

.folder-open {
  color: var(--yellow);
}

.file {
  color: var(--text-muted);
}

.tree-item__name {
  font-size: 13px;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style>
