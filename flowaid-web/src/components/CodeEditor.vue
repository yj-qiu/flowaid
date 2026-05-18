<script setup lang="ts">
import { computed, ref } from 'vue'
import { X, Plus } from 'lucide-vue-next'
import { useEditorStore } from '../stores/editor'
import { useFileTreeStore } from '../stores/fileTree'
import CompileResult from './CompileResult.vue'
import Dialog from './ui/Dialog.vue'
import Button from './ui/Button.vue'

const store = useEditorStore()
const fileTree = useFileTreeStore()

const newFileDialogVisible = ref(false)
const newFileName = ref('')
const textareaRef = ref<HTMLTextAreaElement | null>(null)
const gutterRef = ref<HTMLDivElement | null>(null)

const lineNumbers = computed(() => {
  const count = (store.content.match(/\n/g) || []).length + 1
  return Array.from({ length: count }, (_, i) => i + 1)
})

function onScroll() {
  if (textareaRef.value && gutterRef.value) {
    gutterRef.value.scrollTop = textareaRef.value.scrollTop
  }
}

function onUpdate(value: string) {
  store.setContent(value)
}

function onKeydown(e: KeyboardEvent) {
  if ((e.ctrlKey || e.metaKey) && e.key === 's') {
    e.preventDefault()
    store.save()
  }
}

function tabFileName(path: string): string {
  return path.split('/').pop() || path
}

const saveLabel = computed(() => {
  if (store.saving) return '保存中...'
  if (store.isDirty) return '未保存'
  return ''
})

function showNewFileDialog() {
  newFileName.value = ''
  newFileDialogVisible.value = true
}

function getTargetDir(): string {
  const path = fileTree.selectedPath
  if (!path) return ''
  const node = fileTree.selectedNode
  if (node && node.type === 'directory') return path
  const parts = path.split('/').filter(Boolean)
  parts.pop()
  return parts.join('/')
}

async function confirmNewFile() {
  const name = newFileName.value.trim()
  if (!name) return
  const dir = getTargetDir()
  const fullPath = dir ? `${dir}/${name}` : name
  try {
    await fileTree.addFile(fullPath)
    newFileDialogVisible.value = false
    store.openFile(fullPath)
  } catch (err) {
    console.error('Failed to create file:', err)
  }
}
</script>

<template>
  <div class="code-editor" @keydown="onKeydown">
    <div class="code-editor__tabs" role="tablist">
      <div
        v-for="tab in store.tabs"
        :key="tab.path"
        class="code-editor__tab"
        :class="{ 'code-editor__tab--active': tab.path === store.activeTabPath }"
        role="tab"
        :aria-selected="tab.path === store.activeTabPath"
        @click="store.activeTabPath = tab.path"
      >
        <span class="code-editor__tab-name">{{ tabFileName(tab.path) }}</span>
        <button
          class="code-editor__tab-close"
          aria-label="关闭标签页"
          @click.stop="store.closeTab(tab.path)"
        >
          <X :size="12" />
        </button>
      </div>
      <button
        class="code-editor__tab-add"
        aria-label="新建文件"
        title="新建文件"
        @click="showNewFileDialog"
      >
        <Plus :size="14" />
      </button>
    </div>
    <div class="code-editor__content">
      <template v-if="store.tabs.length > 0">
        <div class="code-editor__header">
          <span class="code-editor__filename">{{ store.currentFile }}</span>
          <span v-if="saveLabel" class="code-editor__save-hint">{{ saveLabel }}</span>
        </div>
        <div class="code-editor__body">
          <div class="code-editor__gutter" ref="gutterRef">
            <div
              v-for="n in lineNumbers"
              :key="n"
              class="code-editor__line-number"
            >{{ n }}</div>
          </div>
          <textarea
            ref="textareaRef"
            class="code-editor__textarea"
            :value="store.content"
            @input="onUpdate(($event.target as HTMLTextAreaElement).value)"
            @scroll="onScroll"
            spellcheck="false"
            aria-label="代码编辑区"
            autocomplete="off"
          ></textarea>
        </div>
        <CompileResult />
      </template>
      <div v-else class="code-editor__default">
        <p class="code-editor__default-hint">新建文本文件开始编辑</p>
        <button class="code-editor__default-btn" @click="showNewFileDialog">
          <Plus :size="16" />
          新建文件
        </button>
      </div>
    </div>

    <Dialog
      :visible="newFileDialogVisible"
      title="新建文件"
      @close="newFileDialogVisible = false"
    >
      <div class="dialog-field">
        <label for="newFileNameInput">文件名</label>
        <input
          id="newFileNameInput"
          v-model="newFileName"
          class="dialog-input"
          placeholder="输入文件名…"
          autocomplete="off"
          @keyup.enter="confirmNewFile"
        />
        <div class="dialog-hint">
          创建在: {{ getTargetDir() || '根目录' }}
        </div>
      </div>
      <template #footer>
        <Button variant="ghost" @click="newFileDialogVisible = false">取消</Button>
        <Button variant="primary" @click="confirmNewFile">创建</Button>
      </template>
    </Dialog>
  </div>
</template>

<style scoped>
.code-editor {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.code-editor__tabs {
  display: flex;
  align-items: stretch;
  height: 32px;
  background: transparent;
  overflow-x: auto;
  flex-shrink: 0;
  scrollbar-width: none;
}

.code-editor__tabs::-webkit-scrollbar {
  height: 0;
}

.code-editor__tab {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 0 10px;
  cursor: pointer;
  white-space: nowrap;
  flex-shrink: 0;
  background: var(--bg-sidebar);
}

.code-editor__tab--active {
  background: var(--bg-surface);
  border: 1px solid var(--border);
  border-bottom: none;
  margin-bottom: -1px;
  z-index: 1;
}

.code-editor__tab-name {
  font-size: 12px;
  color: var(--text-muted);
}

.code-editor__tab--active .code-editor__tab-name {
  color: var(--text-primary);
}

.code-editor__tab-close {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 18px;
  height: 18px;
  background: transparent;
  border: none;
  color: var(--text-muted);
  cursor: pointer;
  border-radius: var(--radius);
  padding: 0;
}

.code-editor__tab-close:hover {
  background: var(--bg-hover);
  color: var(--text-primary);
}

.code-editor__tab-add {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 32px;
  height: 100%;
  background: var(--bg-sidebar);
  border: none;
  color: var(--text-muted);
  cursor: pointer;
  flex-shrink: 0;
}

.code-editor__tab-add:hover {
  background: var(--bg-hover);
  color: var(--text-primary);
}

.code-editor__content {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: var(--bg-surface);
  overflow: hidden;
  border: 1px solid var(--border);
}

.code-editor__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 12px;
  height: 28px;
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
  background: var(--bg-surface);
}

.code-editor__filename {
  font-family: var(--font-mono);
  font-size: 11px;
  color: var(--text-muted);
}

.code-editor__save-hint {
  font-size: 11px;
  color: var(--text-muted);
}

.code-editor__body {
  flex: 1;
  overflow: hidden;
  background: var(--bg-surface);
  display: flex;
}

.code-editor__gutter {
  padding: 12px 0 0 0;
  overflow: hidden;
  min-width: 44px;
  text-align: right;
  user-select: none;
  flex-shrink: 0;
  background: var(--bg-sidebar)
}

.code-editor__line-number {
  padding: 0 10px 0 8px;
  font-family: var(--font-mono);
  font-size: 13px;
  line-height: 1.6;
  color: var(--text-muted);
}

.code-editor__textarea {
  flex: 1;
  width: 100%;
  height: 100%;
  background: var(--bg-surface);
  color: var(--text-primary);
  font-family: var(--font-mono);
  font-size: 13px;
  line-height: 1.6;
  border: none;
  resize: none;
  padding: 12px 16px;
  tab-size: 2;
}

.code-editor__textarea:focus,
.code-editor__textarea:focus-visible {
  outline: none;
}

.code-editor__textarea::selection {
  background: var(--accent);
  color: #fff;
}

.code-editor__default {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 16px;
  height: 100%;
  background: var(--bg-surface);
}

.code-editor__default-hint {
  color: var(--text-muted);
  font-size: 14px;
  margin: 0;
}

.code-editor__default-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  background: var(--bg-sidebar);
  border: 1px solid var(--border);
  color: var(--text-primary);
  font-family: var(--font-ui);
  font-size: 13px;
  cursor: pointer;
  border-radius: var(--radius);
}

.code-editor__default-btn:hover {
  background: var(--bg-hover);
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

.dialog-hint {
  font-size: 11px;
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
