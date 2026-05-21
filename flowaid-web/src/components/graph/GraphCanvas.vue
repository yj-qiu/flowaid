<!-- src/components/graph/GraphCanvas.vue -->
<script setup lang="ts">
import { ref, onMounted, watch } from 'vue'
import * as d3 from 'd3'
import type { GraphModel, GraphNode, GraphEdge } from '../../models/graph'

const props = defineProps<{
  model: GraphModel
  selectedNodeId: string | null
}>()

const emit = defineEmits<{
  (e: 'nodeClick', nodeId: string): void
  (e: 'edgeClick', edgeId: string): void
}>()

const svgRef = ref<SVGSVGElement | null>(null)

function render() {
  if (!svgRef.value || !props.model) return

  const svg = d3.select(svgRef.value)
  svg.selectAll('*').remove()

  // 创建缩放行为
  const zoom = d3.zoom<SVGSVGElement, unknown>()
    .scaleExtent([0.1, 4])
    .on('zoom', (event) => {
      g.attr('transform', event.transform)
    })

  svg.call(zoom)

  const g = svg.append('g')

  // 创建连线
  const edges = g.append('g')
    .selectAll('line')
    .data(props.model.edges)
    .join('line')
    .attr('stroke', '#666')
    .attr('stroke-width', 1.5)
    .attr('x1', (d: GraphEdge) => getNodeX(d.source))
    .attr('y1', (d: GraphEdge) => getNodeY(d.source))
    .attr('x2', (d: GraphEdge) => getNodeX(d.target))
    .attr('y2', (d: GraphEdge) => getNodeY(d.target))
    .on('click', (_: MouseEvent, d: GraphEdge) => {
      emit('edgeClick', `${d.source}-${d.target}`)
    })

  // 创建节点组
  const nodes = g.append('g')
    .selectAll('g')
    .data(props.model.nodes)
    .join('g')
    .attr('cursor', 'pointer')
    .attr('transform', (d: GraphNode) => `translate(${getNodeX(d.id)}, ${getNodeY(d.id)})`)
    .on('click', (_: MouseEvent, d: GraphNode) => {
      emit('nodeClick', d.id)
    })

  // 节点矩形
  nodes.append('rect')
    .attr('fill', (d: GraphNode) => getNodeColor(d.type))
    .attr('stroke', (d: GraphNode) => d.id === props.selectedNodeId ? '#fff' : 'none')
    .attr('stroke-width', 2)
    .attr('rx', 4)
    .attr('width', 120)
    .attr('height', 40)

  // 节点标签
  nodes.append('text')
    .attr('text-anchor', 'middle')
    .attr('dominant-baseline', 'middle')
    .attr('fill', '#fff')
    .attr('font-size', 12)
    .text((d: GraphNode) => d.name)
    .attr('y', 20)
    .attr('x', 60)
}

function getNodeX(nodeId: string): number {
  // 简单的网格布局，后续优化
  const hash = nodeId.split('').reduce((acc, c) => acc + c.charCodeAt(0), 0)
  return (hash % 5) * 150 + 100
}

function getNodeY(nodeId: string): number {
  const hash = nodeId.split('').reduce((acc, c) => acc + c.charCodeAt(0), 0)
  return Math.floor(hash / 5) * 80 + 100
}

function getNodeColor(type: string): string {
  switch (type) {
    case 'module': return '#4a90d9'
    case 'entity': return '#67c23a'
    case 'service': return '#e6a23c'
    default: return '#909399'
  }
}

onMounted(render)
watch(() => props.model, render, { deep: true })
watch(() => props.selectedNodeId, render)
</script>

<template>
  <svg ref="svgRef" class="graph-canvas" width="100%" height="100%"></svg>
</template>

<style scoped>
.graph-canvas {
  background: var(--bg-surface);
  border-radius: 4px;
}
</style>
