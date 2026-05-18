import client from './client'

function buildPathUrl(path: string): string {
  if (!path) return ''
  return '/' + path.split('/').filter(Boolean).map(s => encodeURIComponent(s)).join('/')
}

export async function readContent(path: string): Promise<{ content: string; versionId: string }> {
  const response = await client.get<ArrayBuffer>(`/versioning/files/content${buildPathUrl(path)}`, {
    responseType: 'arraybuffer'
  })
  const decoder = new TextDecoder('utf-8')
  const content = decoder.decode(response.data)
  const versionId = response.headers['x-version-id'] || ''
  return { content, versionId }
}

export async function writeContent(path: string, content: string, baseVersionId: string): Promise<void> {
  const encoder = new TextEncoder()
  const encoded = btoa(String.fromCharCode(...encoder.encode(content)))
  await client.post(`/versioning/files/content${buildPathUrl(path)}`, {
    content: encoded,
    baseVersionId
  })
}
