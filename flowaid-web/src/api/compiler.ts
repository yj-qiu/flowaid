import client from './client'

export interface DiagnosticInfo {
  message: string
  severity: 'ERROR' | 'WARNING' | 'INFO'
  source: string
  line: number
  column: number
}

export interface CompileResult {
  success: boolean
  diagnostics: DiagnosticInfo[]
  moduleCount: number
}

export interface GenerationPlanTask {
  fileId: string
  fileType: string
  outputPath: string
}

export interface GenerationPlanResult {
  success: boolean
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
