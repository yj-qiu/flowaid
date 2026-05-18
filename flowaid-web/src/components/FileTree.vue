<script setup lang="ts">
import { onMounted } from 'vue'
import { Plus, FolderPlus } from 'lucide-vue-next'
import TreeItem from './TreeItem.vue'
import ContextMenu from './ui/ContextMenu.vue'
import Dialog from './ui/Dialog.vue'
import Button from './ui/Button.vue'
import { useFileTreeStore } from '../stores/fileTree'
import { useEditorStore } from '../stores/editor'
import { ref, watch } from 'vue'

const store = useFileTreeStore()
const editorStore = useEditorStore()

const contextMenu = ref({ x: 0, y: 0, visible: false, targetPath: '' })
const dialogVisible = ref(false)
const dialogMode = ref<'file' | 'directory'>('file')
const newName = ref('')
const deleteConfirmVisible = ref(false)

onMounted(() => {
  store.loadRoot()
})

function closeContextMenu() {
  contextMenu.value.visible = false
}

function onTreeContextMenu(e: MouseEvent) {
  e.preventDefault()
  const path = store.selectedPath
  if (!path) return
  contextMenu.value = {
    x: e.clientX,
    y: e.clientY,
    visible: true,
    targetPath: path
  }
}

function showNewFileDialog() {
  dialogMode.value = 'file'
  newName.value = ''
  dialogVisible.value = true
  closeContextMenu()
}

function showNewDirectoryDialog() {
  dialogMode.value = 'directory'
  newName.value = ''
  dialogVisible.value = true
  closeContextMenu()
}

async function confirmCreate() {
  if (!newName.value.trim()) return
  const basePath = contextMenu.value.targetPath || ''
  const fullPath = basePath ? `${basePath}/${newName.value.trim()}` : newName.value.trim()
  if (dialogMode.value === 'file') {
    await store.addFile(fullPath)
  } else {
    await store.addDirectory(fullPath)
  }
  dialogVisible.value = false
}

async function confirmDelete() {
  const path = store.selectedPath
  if (!path) return
  const node = store.selectedNode
  if (!node) return
  closeContextMenu()
  deleteConfirmVisible.value = true
}

async function doDelete() {
  const path = store.selectedPath
  if (!path) return
  const node = store.selectedNode
  if (!node) return
  deleteConfirmVisible.value = false
  await store.remove(path, node.type)
  editorStore.closeTab(path)
}

function openFile(path: string) {
  if (!path) return
  editorStore.openFile(path)
}

watch(() => store.selectedPath, (path) => {
  const node = path ? store.selectedNode : null
  if (node && node.type === 'file') {
    openFile(path!)
  }
})
</script>

<template>
  <div class="file-tree">
    <div class="file-tree__header">
      <span class="file-tree__title">文件</span>
      <div class="file-tree__actions">
        <button class="file-tree__action-btn" aria-label="新建文件" title="新建文件" @click="showNewFileDialog">
          <Plus :size="14" aria-hidden="true" />
        </button>
        <button class="file-tree__action-btn" aria-label="新建文件夹" title="新建文件夹" @click="showNewDirectoryDialog">
          <FolderPlus :size="14" aria-hidden="true" />
        </button>
      </div>
    </div>
    <div class="file-tree__content" @contextmenu.prevent="onTreeContextMenu">
      <TreeItem
        v-if="store.root"
        :node="store.root"
        :depth="0"
      />
      <div v-else-if="store.loading" class="file-tree__loading">加载中...</div>
    </div>

    <ContextMenu
      :x="contextMenu.x"
      :y="contextMenu.y"
      :visible="contextMenu.visible"
      @close="closeContextMenu"
    >
      <button class="context-item" @click="showNewFileDialog">新建文件</button>
      <button class="context-item" @click="showNewDirectoryDialog">新建文件夹</button>
      <div class="context-separator"></div>
      <button class="context-item context-item--danger" @click="confirmDelete">删除</button>
    </ContextMenu>

    <Dialog
      :visible="dialogVisible"
      :title="dialogMode === 'file' ? '新建文件' : '新建文件夹'"
      @close="dialogVisible = false"
    >
      <div class="dialog-field">
        <label for="newNameInput">{{ dialogMode === 'file' ? '文件名' : '文件夹名' }}</label>
        <input
          id="newNameInput"
          v-model="newName"
          class="dialog-input"
          placeholder="输入名称…"
          autocomplete="off"
          @keyup.enter="confirmCreate"
        />
      </div>
      <template #footer>
        <Button variant="ghost" @click="dialogVisible = false">取消</Button>
        <Button variant="primary" @click="confirmCreate">创建</Button>
      </template>
    </Dialog>

    <Dialog
      :visible="deleteConfirmVisible"
      title="确认删除"
      @close="deleteConfirmVisible = false"
    >
      <p>确定删除 <strong>{{ store.selectedPath }}</strong> 吗？此操作不可撤销。</p>
      <template #footer>
        <Button variant="ghost" @click="deleteConfirmVisible = false">取消</Button>
        <Button variant="danger" @click="doDelete">删除</Button>
      </template>
    </Dialog>
  </div>
</template>

<style scoped>
.file-tree {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: var(--bg-sidebar);
  border-right: 1px solid var(--border);
}

.file-tree__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 8px 12px;
  border-bottom: 1px solid var(--border);
  height: 36px;
  flex-shrink: 0;
}

.file-tree__title {
  font-size: 11px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  color: var(--text-muted);
}

.file-tree__actions {
  display: flex;
  gap: 2px;
}

.file-tree__action-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 22px;
  height: 22px;
  background: transparent;
  border: none;
  color: var(--text-muted);
  cursor: pointer;
  border-radius: var(--radius);
}

.file-tree__action-btn:hover {
  background: var(--bg-hover);
  color: var(--text-primary);
}

.file-tree__content {
  flex: 1;
  overflow-y: auto;
  padding: 4px 0;
}

.file-tree__loading {
  padding: 16px;
  text-align: center;
  color: var(--text-muted);
  font-size: 12px;
}

.context-item {
  display: block;
  width: 100%;
  padding: 6px 16px;
  font-size: 12px;
  cursor: pointer;
  background: none;
  border: none;
  color: inherit;
  font-family: inherit;
  text-align: left;
}

.context-item:hover {
  background: var(--bg-hover);
}

.context-item--danger {
  color: var(--red);
}

.context-separator {
  height: 1px;
  background: var(--border);
  margin: 4px 0;
}

.dialog-field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.dialog-field label {
  font-size: 12px;
  color: var(--text-muted);
}

.dialog-input {
  padding: 6px 10px;
  background: var(--bg-primary);
  border: 1px solid var(--border);
  color: var(--text-primary);
  font-family: var(--font-ui);
  font-size: 13px;
  border-radius: var(--radius);
}

.dialog-input:focus {
  outline: none;
}

.dialog-input:focus-visible {
  border-color: var(--accent);
  outline: 2px solid var(--accent);
  outline-offset: 2px;
}
</style>
