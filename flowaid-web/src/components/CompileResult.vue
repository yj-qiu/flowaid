<script setup lang="ts">
import { computed } from 'vue'
import { useEditorStore } from '../stores/editor'
import Alert from './ui/Alert.vue'
import Badge from './ui/Badge.vue'
import Collapse from './ui/Collapse.vue'

const store = useEditorStore()

const hasResult = computed(() => store.compileResult !== null || store.generateResult !== null)

const errorCount = computed(() => {
  if (!store.compileResult) return 0
  return store.compileResult.diagnostics.filter(d => d.severity === 'ERROR').length
})

const warningCount = computed(() => {
  if (!store.compileResult) return 0
  return store.compileResult.diagnostics.filter(d => d.severity === 'WARNING').length
})

const hasErrors = computed(() => errorCount.value > 0)
</script>

<template>
  <div v-if="hasResult" class="compile-result">
    <template v-if="store.compileResult">
      <div class="compile-result__header">
        <span v-if="store.isCompiling" class="compile-result__status compiling">编译中...</span>
        <template v-else>
          <Badge v-if="hasErrors" variant="danger" :count="errorCount">错误</Badge>
          <Badge v-if="warningCount > 0" variant="warning" :count="warningCount">警告</Badge>
          <Badge v-if="!hasErrors" variant="success">编译通过</Badge>
        </template>
      </div>
      <Collapse v-if="!store.isCompiling && hasErrors" title="详细信息">
        <div v-for="(d, i) in store.compileResult.diagnostics" :key="i" class="compile-result__item">
          <Alert :variant="d.severity === 'ERROR' ? 'danger' : 'warning'">
            <span class="compile-result__location">{{ d.source }}:{{ d.line }}</span>
            {{ d.message }}
          </Alert>
        </div>
      </Collapse>
    </template>
    <template v-if="store.generateResult">
      <Alert :variant="store.generateResult.success ? 'success' : 'danger'">
        {{ store.generateResult.message || (store.generateResult.success ? `成功生成 ${store.generateResult.generatedCount} 个文件` : '生成失败') }}
      </Alert>
    </template>
  </div>
</template>

<style scoped>
.compile-result {
  border-top: 1px solid var(--border);
  flex-shrink: 0;
  max-height: 200px;
  overflow-y: auto;
  background: var(--bg-surface);
}

.compile-result__header {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 12px;
}

.compile-result__status {
  font-size: 12px;
  color: var(--text-muted);
}

.compile-result__status.compiling {
  color: var(--accent);
}

.compile-result__item {
  margin-bottom: 4px;
}

.compile-result__location {
  font-family: var(--font-mono);
  font-weight: 600;
  margin-right: 8px;
}
</style>
