// src/models/graph.ts

// ============ 节点类型 ============

export interface ModuleNode {
  type: 'module'
  id: string
  name: string
}

export interface EntityNode {
  type: 'entity'
  id: string
  module: string
  name: string
  fields: Field[]
  extends_?: string
}

export interface ServiceNode {
  type: 'service'
  id: string
  module: string
  name: string
  methods: Method[]
}

export interface MethodNode {
  type: 'method'
  id: string
  name: string
  params: Param[]
  returnType: string
  calls: CallRef[]
}

export interface ControllerNode {
  type: 'controller'
  id: string
  module: string
  name: string
  endpoints: Endpoint[]
}

// ============ 字段和方法定义 ============

export interface Field {
  name: string
  type: string
  optional: boolean
  defaultValue?: string
}

export interface Param {
  name: string
  type: string
  optional: boolean
}

export interface CallRef {
  module: string
  service: string
  method: string
  fullId: string
}

export interface Endpoint {
  method: string
  path: string
  delegates: string
}

// ============ 连线类型 ============

export type GraphEdge =
  | ModuleEdge
  | EntityEdge
  | ServiceEdge

export interface ModuleEdge {
  type: 'depends-on'
  source: string
  target: string
}

export interface EntityEdge {
  type: 'extends' | 'has'
  source: string
  target: string
  label?: string
}

export interface ServiceEdge {
  type: 'call' | 'delegate'
  source: string
  target: string
}

// ============ 图类型 ============

export type GraphNode = ModuleNode | EntityNode | ServiceNode

export interface GraphModel {
  nodes: GraphNode[]
  edges: GraphEdge[]
}

// ============ 展开状态 ============

export interface ExpandedService {
  serviceId: string
  methods: MethodNode[]
}
