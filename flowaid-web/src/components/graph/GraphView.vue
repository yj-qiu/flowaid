<!-- src/components/graph/GraphView.vue -->
<script setup lang="ts">
import { onMounted } from 'vue'
import { useGraphStore } from '../../stores/graph'
import GraphCanvas from './GraphCanvas.vue'
import NodePanel from './NodePanel.vue'

const graphStore = useGraphStore()

onMounted(() => {
  // 初始化时加载模块图
  graphStore.buildFromModuleContext()
})

function onModuleSelect(module: string) {
  graphStore.setCurrentModule(module)
  graphStore.loadModuleGraphs(module)
}

function onGraphTabSelect(type: 'entity' | 'service') {
  graphStore.setGraphType(type)
}

function onNodeClick(nodeId: string) {
  graphStore.selectNode(nodeId)
}

function goBack() {
  graphStore.setCurrentModule(null)
}
</script>

<template>
  <div class="graph-view">
    <!-- 模块选择视图 -->
    <div v-if="!graphStore.currentModule" class="graph-view__select">
      <h2 class="graph-view__title">选择模块</h2>
      <div class="graph-view__module-list">
        <div
          v-for="node in graphStore.moduleGraph.nodes"
          :key="node.id"
          class="graph-view__module-item"
          @click="onModuleSelect(node.id)"
        >
          {{ node.name }}
        </div>
      </div>
    </div>

    <!-- 模块详情视图 -->
    <div v-else class="graph-view__detail">
      <div class="graph-view__header">
        <button class="graph-view__back" @click="goBack">← 返回</button>
        <span class="graph-view__module-name">{{ graphStore.currentModule }}</span>
        <div class="graph-view__tabs">
          <button
            :class="{ active: graphStore.currentGraph === 'entity' }"
            @click="onGraphTabSelect('entity')"
          >
            Entity 图
          </button>
          <button
            :class="{ active: graphStore.currentGraph === 'service' }"
            @click="onGraphTabSelect('service')"
          >
            Service 图
          </button>
        </div>
      </div>

      <div class="graph-view__body">
        <div class="graph-view__canvas">
          <GraphCanvas
            v-if="graphStore.currentGraphModel"
            :model="graphStore.currentGraphModel"
            :selected-node-id="graphStore.selectedNode"
            @node-click="onNodeClick"
          />
        </div>

        <NodePanel
          v-if="graphStore.selectedNodeDetail"
          :node="graphStore.selectedNodeDetail"
          @close="graphStore.selectNode(null)"
        />
      </div>
    </div>
  </div>
</template>

<style scoped>
.graph-view {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.graph-view__select {
  padding: 24px;
}

.graph-view__title {
  font-size: 16px;
  color: var(--text-primary);
  margin-bottom: 16px;
}

.graph-view__module-list {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.graph-view__module-item {
  padding: 12px 24px;
  background: var(--bg-surface);
  border: 1px solid var(--border);
  border-radius: 4px;
  cursor: pointer;
  color: var(--text-primary);
}

.graph-view__module-item:hover {
  background: var(--bg-hover);
}

.graph-view__detail {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.graph-view__header {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 12px 16px;
  border-bottom: 1px solid var(--border);
}

.graph-view__back {
  padding: 4px 12px;
  background: transparent;
  border: 1px solid var(--border);
  border-radius: 4px;
  color: var(--text-primary);
  cursor: pointer;
}

.graph-view__module-name {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
}

.graph-view__tabs {
  display: flex;
  gap: 8px;
  margin-left: auto;
}

.graph-view__tabs button {
  padding: 6px 16px;
  background: transparent;
  border: 1px solid var(--border);
  border-radius: 4px;
  color: var(--text-secondary);
  cursor: pointer;
}

.graph-view__tabs button.active {
  background: var(--accent);
  border-color: var(--accent);
  color: #fff;
}

.graph-view__body {
  flex: 1;
  display: flex;
  overflow: hidden;
}

.graph-view__canvas {
  flex: 1;
  padding: 16px;
}
</style>
