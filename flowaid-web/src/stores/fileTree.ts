import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import { readDirectory, createDirectory, deleteDirectory, createFile, deleteFile, type TreeNode } from '../api/filesystem'

export const useFileTreeStore = defineStore('fileTree', () => {
  const root = ref<TreeNode | null>(null)
  const expandedPaths = ref<Set<string>>(new Set())
  const selectedPath = ref<string | null>(null)
  const loading = ref(false)

  const selectedNode = computed(() => {
    if (!selectedPath.value || !root.value) return null
    return findNode(root.value, selectedPath.value)
  })

  function findNode(node: TreeNode, targetPath: string): TreeNode | null {
    if (node.path === targetPath) return node
    if (node.children) {
      for (const child of node.children) {
        const found = findNode(child, targetPath)
        if (found) return found
      }
    }
    return null
  }

  function mapChildren(items: Array<{ name: string | null; type: string; path: string | null }>): TreeNode[] {
    return items
      .map(itemToTreeNode)
      .sort((a, b) => {
        if (a.type !== b.type) return a.type === 'directory' ? -1 : 1
        return a.name.localeCompare(b.name)
      })
  }

  async function loadRoot() {
    loading.value = true
    try {
      const dir = await readDirectory('')
      root.value = treeNodeFromFolder(dir)
      root.value.children = mapChildren(dir.children)
    } finally {
      loading.value = false
    }
  }

  async function toggleExpand(path: string) {
    if (expandedPaths.value.has(path)) {
      expandedPaths.value.delete(path)
      return
    }
    expandedPaths.value.add(path)
    const node = findNode(root.value!, path)
    if (node && node.type === 'directory' && !node.children) {
      node.loading = true
      try {
        const dir = await readDirectory(path)
        node.children = mapChildren(dir.children)
      } finally {
        node.loading = false
      }
    }
  }

  function select(path: string) {
    selectedPath.value = path
  }

  async function addFile(path: string) {
    await createFile(path)
    await refreshParent(path)
  }

  async function addDirectory(path: string) {
    await createDirectory(path)
    await refreshParent(path)
  }

  async function remove(path: string, type: 'file' | 'directory') {
    if (type === 'file') {
      await deleteFile(path)
    } else {
      await deleteDirectory(path)
    }
    if (selectedPath.value === path) {
      selectedPath.value = null
    }
    await refreshParent(path)
  }

  async function refreshParent(childPath: string) {
    const parentPath = getParentPath(childPath)
    const node = root.value ? findNode(root.value, parentPath) : null
    if (node) {
      const dir = await readDirectory(parentPath)
      node.children = mapChildren(dir.children)
    } else {
      await loadRoot()
    }
  }

  function treeNodeFromFolder(folder: { path: string; children: any[] }): TreeNode {
    return {
      name: folder.path.split('/').filter(Boolean).pop() || '.flowaid',
      path: folder.path,
      type: 'directory',
      children: mapChildren(folder.children)
    }
  }

  function itemToTreeNode(item: { name: string | null; type: string; path: string | null }): TreeNode {
    return {
      name: item.name || (item.path ? item.path.split('/').pop() : '') || '',
      path: item.path || '',
      type: item.type === 'DIRECTORY' ? 'directory' : 'file'
    }
  }

  function getParentPath(path: string): string {
    const parts = path.split('/').filter(Boolean)
    parts.pop()
    return parts.join('/')
  }

  return {
    root,
    expandedPaths,
    selectedPath,
    selectedNode,
    loading,
    loadRoot,
    toggleExpand,
    select,
    addFile,
    addDirectory,
    remove
  }
})
