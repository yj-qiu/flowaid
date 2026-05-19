import client from './client'

export interface TreeNode {
  name: string
  path: string
  type: 'file' | 'directory'
  children?: TreeNode[]
  loading?: boolean
}

export interface FolderDto {
  id: number
  path: string
  parentId: number | null
  children: ResourceItemDto[]
}

export interface ResourceItemDto {
  name: string
  type: 'FILE' | 'DIRECTORY'
  path: string | null
  id: number | null
}

function buildPathUrl(path: string): string {
  if (!path) return ''
  return '/' + path.split('/').filter(Boolean).map(s => encodeURIComponent(s)).join('/')
}

export async function readDirectory(path: string): Promise<FolderDto> {
  const { data } = await client.get<FolderDto>(`/files/directories${buildPathUrl(path)}`)
  return data
}

export async function createDirectory(path: string): Promise<FolderDto> {
  const { data } = await client.post<FolderDto>('/files/directories', { path })
  return data
}

export async function deleteDirectory(path: string): Promise<void> {
  await client.delete(`/files/directories${buildPathUrl(path)}`)
}

export async function createFile(path: string): Promise<ResourceItemDto> {
  const { data } = await client.post<ResourceItemDto>('/files/files', { path })
  return data
}

export async function deleteFile(path: string): Promise<void> {
  await client.delete(`/files/files${buildPathUrl(path)}`)
}

export async function moveResource(oldPath: string, newPath: string, type: 'file' | 'directory'): Promise<void> {
  if (type === 'file') {
    await client.patch(`/files/files${buildPathUrl(oldPath)}`, { newPath })
  } else {
    await client.patch(`/files/directories${buildPathUrl(oldPath)}`, { newPath })
  }
}
