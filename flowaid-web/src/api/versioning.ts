import client from './client'

export async function readContent(path: string): Promise<{ content: string; versionId: string }> {
  const normalized = path.startsWith('/') ? path : `/${path}`
  const response = await client.get<ArrayBuffer>(`/versioning/files/content${normalized}`, {
    responseType: 'arraybuffer'
  })
  const decoder = new TextDecoder('utf-8')
  const content = decoder.decode(response.data)
  const versionId = response.headers['x-version-id'] || ''
  return { content, versionId }
}

export async function writeContent(path: string, content: string, baseVersionId: string): Promise<void> {
  const normalized = path.startsWith('/') ? path : `/${path}`
  const encoder = new TextEncoder()
  const encoded = btoa(String.fromCharCode(...encoder.encode(content)))
  await client.post(`/versioning/files/content${normalized}`, {
    content: encoded,
    baseVersionId
  })
}
