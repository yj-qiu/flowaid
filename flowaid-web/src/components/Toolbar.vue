<script setup lang="ts">
import { Play, Sparkles } from 'lucide-vue-next'
import Button from './ui/Button.vue'
import { useEditorStore } from '../stores/editor'

const store = useEditorStore()
</script>

<template>
  <div class="toolbar">
    <div class="toolbar__left">
      <span class="toolbar__brand">Flowaid</span>
    </div>
    <div class="toolbar__right">
      <Button
        variant="ghost"
        size="sm"
        :loading="store.isCompiling"
        @click="store.runCompile()"
      >
        <Play :size="13" />
        编译
      </Button>
      <div class="toolbar__dropdown-wrapper">
        <Button
          variant="success"
          size="sm"
          :loading="store.isGenerating"
          @click="store.runCompileAndGenerate()"
        >
          <Sparkles :size="13" />
          编译并生成
        </Button>
      </div>
    </div>
  </div>
</template>

<style scoped>
.toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: var(--toolbar-height);
  padding: 0 12px;
  background: var(--bg-primary);
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
}

.toolbar__left {
  display: flex;
  align-items: center;
  gap: 8px;
}

.toolbar__brand {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
  letter-spacing: 0.3px;
}

.toolbar__right {
  display: flex;
  align-items: center;
  gap: 6px;
}

.toolbar__dropdown-wrapper {
  position: relative;
}
</style>
