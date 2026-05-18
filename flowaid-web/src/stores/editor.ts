import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { readContent, writeContent } from '../api/versioning'
import { compile, generate, compileAndGenerate, type GenerateResult } from '../api/compiler'

export interface CompileResultData {
  success: boolean
  diagnostics: Array<{ message: string; severity: 'ERROR' | 'WARNING' | 'INFO'; source: string; line: number; column: number }>
  moduleCount: number
}

interface EditorTab {
  path: string
  content: string
  originalContent: string
  versionId: string
}

export const useEditorStore = defineStore('editor', () => {
  const tabs = ref<EditorTab[]>([])
  const activeTabPath = ref<string | null>(null)
  const saving = ref(false)
  const isCompiling = ref(false)
  const isGenerating = ref(false)
  const compileResult = ref<CompileResultData | null>(null)
  const generateResult = ref<GenerateResult | null>(null)

  const activeTab = computed(() => {
    if (!activeTabPath.value) return null
    return tabs.value.find(t => t.path === activeTabPath.value) || null
  })

  const currentFile = computed(() => activeTab.value?.path || null)
  const content = computed(() => activeTab.value?.content || '')
  const isDirty = computed(() => {
    const tab = activeTab.value
    return tab ? tab.content !== tab.originalContent : false
  })

  function findTab(path: string): EditorTab | undefined {
    return tabs.value.find(t => t.path === path)
  }

  async function openFile(path: string) {
    const existing = findTab(path)
    if (existing) {
      activeTabPath.value = path
      return
    }
    try {
      const result = await readContent(path)
      tabs.value.push({
        path,
        content: result.content,
        originalContent: result.content,
        versionId: result.versionId
      })
      activeTabPath.value = path
    } catch (err) {
      console.error('Failed to open file:', err)
    }
  }

  function closeTab(path: string) {
    const idx = tabs.value.findIndex(t => t.path === path)
    if (idx === -1) return
    tabs.value.splice(idx, 1)
    if (activeTabPath.value === path) {
      if (tabs.value.length > 0) {
        const nextIdx = Math.min(idx, tabs.value.length - 1)
        activeTabPath.value = tabs.value[nextIdx].path
      } else {
        activeTabPath.value = null
      }
    }
  }

  function setContent(value: string) {
    const tab = activeTab.value
    if (tab) {
      tab.content = value
    }
  }

  async function save() {
    const tab = activeTab.value
    if (!tab || tab.content === tab.originalContent) return
    saving.value = true
    try {
      await writeContent(tab.path, tab.content, tab.versionId)
      tab.originalContent = tab.content
      const result = await readContent(tab.path)
      tab.versionId = result.versionId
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

  function closeAllTabs() {
    tabs.value = []
    activeTabPath.value = null
    compileResult.value = null
    generateResult.value = null
  }

  return {
    tabs,
    activeTabPath,
    currentFile,
    content,
    saving,
    isDirty,
    isCompiling,
    isGenerating,
    compileResult,
    generateResult,
    openFile,
    closeTab,
    setContent,
    save,
    runCompile,
    runGenerate,
    runCompileAndGenerate,
    closeAllTabs
  }
})
