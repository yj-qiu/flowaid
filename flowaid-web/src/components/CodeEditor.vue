<script setup lang="ts">
import { computed } from 'vue'
import { useEditorStore } from '../stores/editor'
import CompileResult from './CompileResult.vue'

const store = useEditorStore()

function onUpdate(value: string) {
  store.content = value
}

function onKeydown(e: KeyboardEvent) {
  if ((e.ctrlKey || e.metaKey) && e.key === 's') {
    e.preventDefault()
    store.save()
  }
}

const saveLabel = computed(() => {
  if (store.saving) return '保存中...'
  if (store.isDirty) return '未保存'
  return ''
})
</script>

<template>
  <div class="code-editor" @keydown="onKeydown">
    <template v-if="store.currentFile">
      <div class="code-editor__header">
        <span class="code-editor__filename">{{ store.currentFile }}</span>
        <span v-if="saveLabel" class="code-editor__save-hint">{{ saveLabel }}</span>
      </div>
      <div class="code-editor__body">
        <textarea
          class="code-editor__textarea"
          :value="store.content"
          @input="onUpdate(($event.target as HTMLTextAreaElement).value)"
          spellcheck="false"
        ></textarea>
      </div>
      <CompileResult />
    </template>
    <div v-else class="code-editor__empty">
      <p>选择一个文件开始编辑</p>
    </div>
  </div>
</template>

<style scoped>
.code-editor {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: var(--bg-primary);
}

.code-editor__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 12px;
  height: 36px;
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
}

.code-editor__filename {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-primary);
}

.code-editor__save-hint {
  font-size: 11px;
  color: var(--text-muted);
}

.code-editor__body {
  flex: 1;
  overflow: hidden;
}

.code-editor__textarea {
  width: 100%;
  height: 100%;
  background: var(--bg-primary);
  color: var(--text-primary);
  font-family: var(--font-mono);
  font-size: 13px;
  line-height: 1.6;
  border: none;
  outline: none;
  resize: none;
  padding: 12px 16px;
  tab-size: 2;
}

.code-editor__textarea::selection {
  background: var(--accent);
  color: #fff;
}

.code-editor__empty {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: var(--text-muted);
  font-size: 14px;
}
</style>
