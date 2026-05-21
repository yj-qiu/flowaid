// src/stores/graph.ts
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import type { GraphModel, ExpandedService, EntityNode, ServiceNode } from '../models/graph'
import {
  fetchModuleGraph,
  fetchEntityGraph,
  fetchServiceGraph
} from '../api/compiler'

export type GraphType = 'module' | 'entity' | 'service' | null

export const useGraphStore = defineStore('graph', () => {
  // 当前图形类型
  const currentGraph = ref<GraphType>(null)

  // 当前选中的模块
  const currentModule = ref<string | null>(null)

  // 图数据
  const moduleGraph = ref<GraphModel>({ nodes: [], edges: [] })
  const entityGraph = ref<GraphModel>({ nodes: [], edges: [] })
  const serviceGraph = ref<GraphModel>({ nodes: [], edges: [] })

  // 展开的服务（显示方法）
  const expandedServices = ref<Map<string, ExpandedService>>(new Map())

  // 选中的节点
  const selectedNode = ref<string | null>(null)

  // 当前图的 GraphModel
  const currentGraphModel = computed<GraphModel>(() => {
    switch (currentGraph.value) {
      case 'module':
        return moduleGraph.value
      case 'entity':
        return entityGraph.value
      case 'service':
        return serviceGraph.value
      default:
        return { nodes: [], edges: [] }
    }
  })

  // 选中节点详情
  const selectedNodeDetail = computed<EntityNode | ServiceNode | null>(() => {
    if (!selectedNode.value) return null
    const nodeId = selectedNode.value
    // 在 entityGraph 中查找
    const entity = entityGraph.value.nodes.find(n => n.id === nodeId)
    if (entity) return entity as EntityNode
    // 在 serviceGraph 中查找
    const service = serviceGraph.value.nodes.find(n => n.id === nodeId)
    if (service) return service as ServiceNode
    return null
  })

  // 设置当前图形类型
  function setGraphType(type: GraphType) {
    currentGraph.value = type
    selectedNode.value = null
  }

  // 设置当前模块
  function setCurrentModule(module: string | null) {
    currentModule.value = module
    currentGraph.value = null
    selectedNode.value = null
    expandedServices.value.clear()
  }

  // 更新图数据
  function setModuleGraph(model: GraphModel) {
    moduleGraph.value = model
  }

  function setEntityGraph(model: GraphModel) {
    entityGraph.value = model
  }

  function setServiceGraph(model: GraphModel) {
    serviceGraph.value = model
  }

  // 展开/收起服务
  function toggleServiceExpand(serviceId: string, methods?: ExpandedService['methods']) {
    if (expandedServices.value.has(serviceId)) {
      expandedServices.value.delete(serviceId)
    } else if (methods) {
      expandedServices.value.set(serviceId, { serviceId, methods })
    }
  }

  // 选择节点
  function selectNode(nodeId: string | null) {
    selectedNode.value = nodeId
  }

  // 从 ModuleContext 构建图
  async function buildFromModuleContext() {
    const moduleData = await fetchModuleGraph()
    setModuleGraph({
      nodes: moduleData.nodes.map(n => ({ type: 'module', id: n.id, name: n.name })),
      edges: moduleData.edges.map(e => ({ type: 'depends-on', source: e.source, target: e.target }))
    })
  }

  // 加载模块的 Entity 和 Service 图
  async function loadModuleGraphs(moduleName: string) {
    const [entityData, serviceData] = await Promise.all([
      fetchEntityGraph(moduleName),
      fetchServiceGraph(moduleName)
    ])
    setEntityGraph({
      nodes: entityData.nodes.map(n => ({
        type: 'entity',
        id: n.id,
        module: n.module,
        name: n.name,
        fields: n.fields,
        extends_: n.extends_
      })),
      edges: entityData.edges.map(e => ({
        type: e.type as 'extends' | 'has',
        source: e.source,
        target: e.target,
        label: e.label
      }))
    })
    setServiceGraph({
      nodes: serviceData.nodes.map(n => ({
        type: 'service',
        id: n.id,
        module: n.module,
        name: n.name,
        methods: n.methods
      })),
      edges: serviceData.edges.map(e => ({
        type: e.type as 'call' | 'delegate',
        source: e.source,
        target: e.target
      }))
    })
  }

  return {
    currentGraph,
    currentModule,
    moduleGraph,
    entityGraph,
    serviceGraph,
    expandedServices,
    selectedNode,
    selectedNodeDetail,
    currentGraphModel,
    setGraphType,
    setCurrentModule,
    setModuleGraph,
    setEntityGraph,
    setServiceGraph,
    toggleServiceExpand,
    selectNode,
    buildFromModuleContext,
    loadModuleGraphs
  }
})
