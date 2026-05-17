import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { readContent, writeContent } from '../api/versioning'
import { compile, generate, compileAndGenerate, type CompileResult, type GenerateResult } from '../api/compiler'

export interface CompileResultData {
  success: boolean
  diagnostics: Array<{ message: string; severity: 'ERROR' | 'WARNING' | 'INFO'; source: string; line: number; column: number }>
  moduleCount: number
}

export const useEditorStore = defineStore('editor', () => {
  const currentFile = ref<string | null>(null)
  const content = ref('')
  const originalContent = ref('')
  const versionId = ref<string | null>(null)
  const saving = ref(false)
  const isCompiling = ref(false)
  const isGenerating = ref(false)
  const compileResult = ref<CompileResultData | null>(null)
  const generateResult = ref<GenerateResult | null>(null)

  const isDirty = computed(() => content.value !== originalContent.value)

  async function openFile(path: string) {
    try {
      const result = await readContent(path)
      currentFile.value = path
      content.value = result.content
      originalContent.value = result.content
      versionId.value = result.versionId
      compileResult.value = null
      generateResult.value = null
    } catch (err) {
      console.error('Failed to open file:', err)
    }
  }

  async function save() {
    if (!currentFile.value || !versionId.value || !isDirty.value) return
    saving.value = true
    try {
      await writeContent(currentFile.value, content.value, versionId.value)
      originalContent.value = content.value
      const result = await readContent(currentFile.value)
      versionId.value = result.versionId
    } catch (err) {
      console.error('Failed to save file:', err)
      throw err
    } finally {
      saving.value = false
    }
  }

  async function runCompile() {
    isCompiling.value = true
    compileResult.value = null
    try {
      const result = await compile()
      compileResult.value = {
        success: result.success,
        diagnostics: result.diagnostics,
        moduleCount: result.moduleCount
      }
    } catch (err) {
      compileResult.value = {
        success: false,
        diagnostics: [{ message: '编译请求失败', severity: 'ERROR', source: 'system', line: 0, column: 0 }],
        moduleCount: 0
      }
    } finally {
      isCompiling.value = false
    }
  }

  async function runGenerate() {
    isGenerating.value = true
    generateResult.value = null
    try {
      const result = await generate()
      generateResult.value = result
    } catch (err) {
      generateResult.value = { success: false, generatedCount: 0, message: '生成请求失败' }
    } finally {
      isGenerating.value = false
    }
  }

  async function runCompileAndGenerate() {
    isCompiling.value = true
    isGenerating.value = true
    compileResult.value = null
    generateResult.value = null
    try {
      const result = await compileAndGenerate()
      generateResult.value = result
    } catch (err) {
      generateResult.value = { success: false, generatedCount: 0, message: '编译并生成请求失败' }
    } finally {
      isCompiling.value = false
      isGenerating.value = false
    }
  }

  function closeFile() {
    currentFile.value = null
    content.value = ''
    originalContent.value = ''
    versionId.value = null
    compileResult.value = null
    generateResult.value = null
  }

  return {
    currentFile,
    content,
    originalContent,
    versionId,
    saving,
    isDirty,
    isCompiling,
    isGenerating,
    compileResult,
    generateResult,
    openFile,
    save,
    runCompile,
    runGenerate,
    runCompileAndGenerate,
    closeFile
  }
})
