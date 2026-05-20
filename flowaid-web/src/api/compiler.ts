import client from './client'

export interface DiagnosticInfo {
  level: 'ERROR' | 'WARNING' | 'INFO'
  message: string
  source: string
  line: number
  column: number
}

export interface CompileResult {
  success: boolean
  modules: string[]
  services: string[]
  controllers: string[]
  entities: string[]
  enums: string[]
  utils: string[]
  components: string[]
  diagnostics: DiagnosticInfo[]
}

export interface GenerationPlanTask {
  fileId: string
  fileName: string
  moduleName: string
  type: string
  relativePath: string
}

export interface GenerationPlanResult {
  success: boolean
  message: string
  tasks: GenerationPlanTask[]
}

export interface GenerateResult {
  success: boolean
  generatedCount: number
  message: string
}

export async function compile(): Promise<CompileResult> {
  const { data } = await client.post<CompileResult>('/compiler/compile')
  return data
}

export async function plan(): Promise<GenerationPlanResult> {
  const { data } = await client.post<GenerationPlanResult>('/compiler/plan')
  return data
}

export async function generate(): Promise<GenerateResult> {
  const { data } = await client.post<GenerateResult>('/compiler/generate')
  return data
}

export async function compileAndGenerate(): Promise<GenerateResult> {
  const { data } = await client.post<GenerateResult>('/compiler/compile-and-generate')
  return data
}

export async function generateByFileId(fileId: string): Promise<GenerateResult> {
  const { data } = await client.post<GenerateResult>(`/compiler/generate/${fileId}`)
  return data
}
