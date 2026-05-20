import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { readContent, writeContent } from '../api/versioning'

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

  function closeAllTabs() {
    tabs.value = []
    activeTabPath.value = null
  }

  return {
    tabs,
    activeTabPath,
    currentFile,
    content,
    saving,
    isDirty,
    openFile,
    closeTab,
    setContent,
    save,
    closeAllTabs
  }
})
