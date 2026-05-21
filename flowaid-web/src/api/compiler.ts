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

// ============ Graph API ============

export interface ModuleGraphNode {
  id: string
  name: string
}

export interface ModuleGraphEdge {
  source: string
  target: string
  type: string
}

export interface ModuleGraphResponse {
  nodes: ModuleGraphNode[]
  edges: ModuleGraphEdge[]
}

export interface EntityGraphNode {
  id: string
  module: string
  name: string
  fields: Array<{ name: string; type: string; optional: boolean }>
  extends_?: string
}

export interface EntityGraphEdge {
  source: string
  target: string
  type: string
  label?: string
}

export interface EntityGraphResponse {
  nodes: EntityGraphNode[]
  edges: EntityGraphEdge[]
}

export interface ServiceGraphNode {
  id: string
  module: string
  name: string
  methods: Array<{
    name: string
    params: Array<{ name: string; type: string; optional: boolean }>
    returnType: string
    calls: Array<{ module: string; service: string; method: string; fullId: string }>
  }>
}

export interface ServiceGraphEdge {
  source: string
  target: string
  type: string
}

export interface ServiceGraphResponse {
  nodes: ServiceGraphNode[]
  edges: ServiceGraphEdge[]
}

export async function fetchModuleGraph(): Promise<ModuleGraphResponse> {
  const { data } = await client.get<ModuleGraphResponse>('/compiler/graph/module')
  return data
}

export async function fetchEntityGraph(module: string): Promise<EntityGraphResponse> {
  const { data } = await client.get<EntityGraphResponse>(`/compiler/graph/entity/${module}`)
  return data
}

export async function fetchServiceGraph(module: string): Promise<ServiceGraphResponse> {
  const { data } = await client.get<ServiceGraphResponse>(`/compiler/graph/service/${module}`)
  return data
}
