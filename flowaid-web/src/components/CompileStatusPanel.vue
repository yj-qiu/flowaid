<script setup lang="ts">
import { computed } from 'vue'
import { ChevronRight } from 'lucide-vue-next'
import { useCompilerStore } from '../stores/compiler'
import { useCompiler } from '../composables/useCompiler'
import Badge from './ui/Badge.vue'
import Alert from './ui/Alert.vue'

const store = useCompilerStore()
const { compile, plan, generate } = useCompiler()

const isRunning = computed(() => store.isCompiling || store.isGenerating)

function handleStepClick(label: string) {
  if (isRunning.value) return
  if (label === '编译') compile()
  else if (label === '计划') plan()
  else if (label === '生成') generate()
}

interface StepState {
  label: string
  status: 'pending' | 'active' | 'done' | 'error'
}

const steps = computed<StepState[]>(() => {
  const phase = store.phase
  const base: StepState[] = [
    { label: '编译', status: 'pending' },
    { label: '计划', status: 'pending' },
    { label: '生成', status: 'pending' }
  ]

  switch (phase) {
    case 'idle':
      break
    case 'compiling':
      base[0].status = 'active'
      break
    case 'compiled':
      base[0].status = 'done'
      break
    case 'planning':
      base[0].status = 'done'
      base[1].status = 'active'
      break
    case 'planned':
      base[0].status = 'done'
      base[1].status = 'done'
      break
    case 'generating':
      base[0].status = 'done'
      base[1].status = 'done'
      base[2].status = 'active'
      break
    case 'generated':
      base[0].status = 'done'
      base[1].status = 'done'
      base[2].status = 'done'
      break
    case 'failed':
      if (store.compileResult && !store.compileResult.success) {
        base[0].status = 'error'
      } else if (store.planResult && !store.planResult.success) {
        base[0].status = 'done'
        base[1].status = 'error'
      } else if (store.generateResult && !store.generateResult.success) {
        base[0].status = 'done'
        base[1].status = 'done'
        base[2].status = 'error'
      } else {
        base[0].status = 'error'
      }
      break
  }

  return base
})

const errorCount = computed(() => {
  if (!store.compileResult) return 0
  return store.compileResult.diagnostics.filter(d => d.level === 'ERROR').length
})

const warningCount = computed(() => {
  if (!store.compileResult) return 0
  return store.compileResult.diagnostics.filter(d => d.level === 'WARNING').length
})

const hasErrors = computed(() => errorCount.value > 0)
</script>

<template>
  <div class="compile-status">
    <div class="compile-status__header">
      <span class="compile-status__title">编译状态</span>
    </div>

    <div class="compile-status__pipeline">
      <div
        v-for="(step, i) in steps"
        :key="step.label"
        class="pipeline-step"
        :class="[`pipeline-step--${step.status}`, { 'pipeline-step--clickable': step.status !== 'active' && !isRunning }]"
        :title="step.label"
        @click="handleStepClick(step.label)"
      >
        <div class="pipeline-step__indicator">
          <svg v-if="step.status === 'done'" class="pipeline-step__icon" viewBox="0 0 12 12" width="12" height="12">
            <path d="M2 6l3 3 5-5" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
          <svg v-else-if="step.status === 'error'" class="pipeline-step__icon" viewBox="0 0 12 12" width="12" height="12">
            <path d="M3 3l6 6M9 3l-6 6" stroke="currentColor" stroke-width="2" fill="none" stroke-linecap="round"/>
          </svg>
        </div>
        <div v-if="i < steps.length - 1" class="pipeline-step__connector">
          <div class="pipeline-step__connector-fill" :class="{ 'pipeline-step__connector-fill--filled': step.status === 'done' }"></div>
        </div>
        <span class="pipeline-step__label">{{ step.label }}</span>
      </div>
    </div>

    <div class="compile-status__body">
      <div v-if="store.phase === 'idle'" class="compile-status__placeholder">
        等待编译
      </div>

      <div v-if="store.phase === 'compiled' && store.compileResult">
        <div class="compile-status__summary">
          <Badge v-if="hasErrors" variant="danger" :count="errorCount">错误</Badge>
          <Badge v-if="warningCount > 0" variant="warning" :count="warningCount">警告</Badge>
          <Badge v-if="!hasErrors" variant="success">编译通过</Badge>
          <span class="compile-status__modules">{{ store.compileResult.modules.length }} 个模块</span>
        </div>
        <details
          v-for="(d, i) in store.compileResult.diagnostics"
          :key="i"
          class="diagnostic-item"
          :class="`diagnostic-item--${d.level.toLowerCase()}`"
        >
          <summary class="diagnostic-item__summary">
            <ChevronRight :size="12" class="diagnostic-item__arrow" />
            <span class="diagnostic-item__location">{{ d.source }}:{{ d.line }}</span>
          </summary>
          <div class="diagnostic-item__body">{{ d.message }}</div>
        </details>
      </div>

      <div v-if="store.phase === 'planned' && store.planResult">
        <Alert :variant="store.planResult.success ? 'success' : 'danger'">
          {{ store.planResult.message }}
        </Alert>
        <div v-if="store.planResult.tasks.length > 0" class="compile-status__tasks">
          <div v-for="task in store.planResult.tasks" :key="task.fileId" class="compile-status__task">
            <span class="compile-status__task-type">{{ task.type }}</span>
            <span class="compile-status__task-name">{{ task.fileName }}</span>
            <span class="compile-status__task-module">{{ task.moduleName }}</span>
          </div>
        </div>
      </div>

      <div v-if="store.phase === 'generated' && store.generateResult">
        <Alert :variant="store.generateResult.success ? 'success' : 'danger'">
          {{ store.generateResult.message || (store.generateResult.success ? `成功生成 ${store.generateResult.generatedCount} 个文件` : '生成失败') }}
        </Alert>
      </div>

      <div v-if="store.phase === 'failed'">
        <div v-if="store.compileResult" class="compile-status__summary">
          <Badge v-if="hasErrors" variant="danger" :count="errorCount">错误</Badge>
          <Badge v-if="!hasErrors && store.compileResult.success === false" variant="danger">编译失败</Badge>
        </div>
        <details
          v-for="(d, i) in store.compileResult.diagnostics"
          :key="i"
          class="diagnostic-item diagnostic-item--error"
        >
          <summary class="diagnostic-item__summary">
            <ChevronRight :size="12" class="diagnostic-item__arrow" />
            <span class="diagnostic-item__location">{{ d.source }}:{{ d.line }}</span>
          </summary>
          <div class="diagnostic-item__body">{{ d.message }}</div>
        </details>
        <div v-if="store.generateResult && !store.generateResult.success" class="compile-status__generate-error">
          <Alert variant="danger">
            {{ store.generateResult.message || '生成失败' }}
          </Alert>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.compile-status {
  height: 100%;
  display: flex;
  flex-direction: column;
  background: var(--bg-sidebar);
  border-right: 1px solid var(--border);
}

.compile-status__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 8px 12px;
  border-bottom: 1px solid var(--border);
  height: 36px;
  flex-shrink: 0;
}

.compile-status__title {
  font-size: 11px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  color: var(--text-muted);
}

.compile-status__pipeline {
  display: flex;
  align-items: flex-start;
  padding: 16px 16px 12px;
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
}

.pipeline-step {
  display: flex;
  flex-direction: column;
  align-items: center;
  position: relative;
  flex: 1;
  gap: 6px;
}

.pipeline-step--clickable {
  cursor: pointer;
}

.pipeline-step--clickable:hover .pipeline-step__indicator {
  transform: scale(1.1);
}

.pipeline-step--clickable:active .pipeline-step__indicator {
  transform: scale(0.95);
}

.pipeline-step__indicator {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  z-index: 1;
  transition: all 0.3s ease;
}

.pipeline-step--pending .pipeline-step__indicator {
  background: var(--bg-hover);
  border: 2px solid var(--border);
  color: var(--text-muted);
}

.pipeline-step--active .pipeline-step__indicator {
  background: var(--accent);
  border: 2px solid var(--accent);
  color: #fff;
  box-shadow: 0 0 0 4px color-mix(in srgb, var(--accent) 25%, transparent);
}

@keyframes pulse-glow {
  0%, 100% { box-shadow: 0 0 0 4px color-mix(in srgb, var(--accent) 25%, transparent); }
  50% { box-shadow: 0 0 0 8px color-mix(in srgb, var(--accent) 15%, transparent); }
}

.pipeline-step--active .pipeline-step__indicator {
  animation: pulse-glow 1.5s ease-in-out infinite;
}

.pipeline-step--done .pipeline-step__indicator {
  background: var(--green);
  border: 2px solid var(--green);
  color: #fff;
}

.pipeline-step--error .pipeline-step__indicator {
  background: var(--red);
  border: 2px solid var(--red);
  color: #fff;
}

.pipeline-step__icon {
  display: block;
}

.pipeline-step__connector {
  position: absolute;
  top: 11px;
  left: calc(50% + 14px);
  right: calc(-50% + 14px);
  height: 2px;
  background: var(--border);
  z-index: 0;
}

.pipeline-step__connector-fill {
  height: 100%;
  background: var(--green);
  transition: width 0.3s ease;
  width: 0;
}

.pipeline-step__connector-fill--filled {
  width: 100%;
}

.pipeline-step__label {
  font-size: 11px;
  color: var(--text-muted);
  white-space: nowrap;
  transition: color 0.3s ease;
}

.pipeline-step--active .pipeline-step__label {
  color: var(--accent);
  font-weight: 600;
}

.pipeline-step--done .pipeline-step__label {
  color: var(--green);
}

.pipeline-step--error .pipeline-step__label {
  color: var(--red);
}

.compile-status__body {
  flex: 1;
  overflow-y: auto;
  padding: 8px 12px;
}

.compile-status__placeholder {
  color: var(--text-muted);
  font-size: 12px;
  text-align: center;
  padding-top: 24px;
}

.compile-status__tasks {
  display: flex;
  flex-direction: column;
  gap: 4px;
  margin-top: 8px;
}

.compile-status__task {
  display: grid;
  grid-template-columns: auto 1fr auto;
  gap: 8px;
  font-size: 12px;
  padding: 4px 8px;
  background: var(--bg-hover);
  border-radius: var(--radius);
}

.compile-status__task-type {
  color: var(--accent);
  font-family: var(--font-mono);
  font-size: 11px;
}

.compile-status__task-name {
  color: var(--text-primary);
}

.compile-status__task-module {
  color: var(--text-muted);
  font-size: 11px;
}

.compile-status__summary {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 8px;
  flex-wrap: wrap;
}

.compile-status__modules {
  font-size: 11px;
  color: var(--text-muted);
  margin-left: auto;
}

.compile-status__generate-error {
  margin-top: 12px;
}

.diagnostic-item {
  margin-bottom: 4px;
  border: 1px solid var(--border);
  border-radius: var(--radius);
  overflow: hidden;
}

.diagnostic-item--error {
  border-color: color-mix(in srgb, var(--red) 40%, transparent);
  background: color-mix(in srgb, var(--red) 8%, transparent);
}

.diagnostic-item--warning {
  border-color: color-mix(in srgb, var(--yellow) 40%, transparent);
  background: color-mix(in srgb, var(--yellow) 8%, transparent);
}

.diagnostic-item__summary {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 10px;
  cursor: pointer;
  font-size: 12px;
  user-select: none;
  list-style: none;
}

.diagnostic-item__summary::-webkit-details-marker {
  display: none;
}

.diagnostic-item[open] .diagnostic-item__arrow {
  transform: rotate(90deg);
}

.diagnostic-item__arrow {
  transition: transform 150ms;
  color: var(--text-muted);
  flex-shrink: 0;
}

.diagnostic-item__location {
  font-family: var(--font-mono);
  font-weight: 600;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  min-width: 0;
  flex: 1;
}

.diagnostic-item[open] .diagnostic-item__location {
  white-space: normal;
  overflow: visible;
  text-overflow: unset;
  word-break: break-all;
}

.diagnostic-item--error .diagnostic-item__location {
  color: var(--red);
}

.diagnostic-item--warning .diagnostic-item__location {
  color: var(--yellow);
}

.diagnostic-item__body {
  padding: 8px 12px;
  padding-top: 0;
  font-size: 12px;
  font-family: var(--font-body);
  color: var(--text-primary);
  white-space: pre-wrap;
  word-break: break-word;
  border-top: 1px solid var(--border);
  margin: 0;
}

.diagnostic-item--error .diagnostic-item__body {
  border-top-color: color-mix(in srgb, var(--red) 20%, transparent);
}

.diagnostic-item--warning .diagnostic-item__body {
  border-top-color: color-mix(in srgb, var(--yellow) 20%, transparent);
}
</style>