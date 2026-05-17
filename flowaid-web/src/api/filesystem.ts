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
  path: string
  id: number | null
}

export async function readDirectory(path: string): Promise<FolderDto> {
  const normalized = path.startsWith('/') ? path : `/${path}`
  const { data } = await client.get<FolderDto>(`/files/directories${normalized}`)
  return data
}

export async function createDirectory(path: string): Promise<FolderDto> {
  const { data } = await client.post<FolderDto>('/files/directories', { path })
  return data
}

export async function deleteDirectory(path: string): Promise<void> {
  const normalized = path.startsWith('/') ? path : `/${path}`
  await client.delete(`/files/directories${normalized}`)
}

export async function createFile(path: string): Promise<ResourceItemDto> {
  const { data } = await client.post<ResourceItemDto>('/files', { path })
  return data
}

export async function deleteFile(path: string): Promise<void> {
  const normalized = path.startsWith('/') ? path : `/${path}`
  await client.delete(`/files${normalized}`)
}

export async function moveResource(oldPath: string, newPath: string, type: 'file' | 'directory'): Promise<void> {
  const normalized = oldPath.startsWith('/') ? oldPath : `/${oldPath}`
  const endpoint = type === 'file' ? '/files' : '/directories'
  await client.patch(`${endpoint}${normalized}`, { newPath })
}
