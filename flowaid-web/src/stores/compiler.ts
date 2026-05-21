import { defineStore } from 'pinia'
import { ref } from 'vue'
import { type GenerateResult, type CompileResult, type GenerationPlanResult } from '../api/compiler'

export type CompilationPhase =
  | 'idle'
  | 'compiling'
  | 'compiled'
  | 'planning'
  | 'planned'
  | 'generating'
  | 'generated'
  | 'failed'

export type CompileResultData = CompileResult

export const useCompilerStore = defineStore('compiler', () => {
  const isCompiling = ref(false)
  const isGenerating = ref(false)
  const compileResult = ref<CompileResultData | null>(null)
  const planResult = ref<GenerationPlanResult | null>(null)
  const generateResult = ref<GenerateResult | null>(null)
  const phase = ref<CompilationPhase>('idle')
  const sidebarView = ref<'files' | 'compile'>('files')
  const graphViewEnabled = ref(false)

  function reset() {
    compileResult.value = null
    planResult.value = null
    generateResult.value = null
    phase.value = 'idle'
  }

  return {
    isCompiling,
    isGenerating,
    compileResult,
    planResult,
    generateResult,
    phase,
    sidebarView,
    graphViewEnabled,
    reset
  }
})