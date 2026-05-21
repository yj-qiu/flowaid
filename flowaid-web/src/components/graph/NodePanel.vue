<!-- src/components/graph/NodePanel.vue -->
<script setup lang="ts">
import { X } from 'lucide-vue-next'
import type { EntityNode, ServiceNode } from '../../models/graph'

const props = defineProps<{
  node: EntityNode | ServiceNode
}>()

const emit = defineEmits<{
  (e: 'close'): void
}>()

function isEntityNode(node: EntityNode | ServiceNode): node is EntityNode {
  return node.type === 'entity'
}

function isServiceNode(node: EntityNode | ServiceNode): node is ServiceNode {
  return node.type === 'service'
}
</script>

<template>
  <aside class="node-panel">
    <div class="node-panel__header">
      <span class="node-panel__title">{{ node.name }}</span>
      <button class="node-panel__close" @click="emit('close')">
        <X :size="16" />
      </button>
    </div>

    <div class="node-panel__body">
      <!-- Entity 详情 -->
      <template v-if="isEntityNode(node)">
        <div class="node-panel__section">
          <h4>字段</h4>
          <table class="node-panel__fields">
            <thead>
              <tr>
                <th>名称</th>
                <th>类型</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="field in node.fields" :key="field.name">
                <td>{{ field.name }}</td>
                <td>{{ field.type }}</td>
              </tr>
            </tbody>
          </table>
        </div>
        <div v-if="node.extends_" class="node-panel__section">
          <h4>继承</h4>
          <span class="node-panel__extends">{{ node.extends_ }}</span>
        </div>
      </template>

      <!-- Service 详情 -->
      <template v-if="isServiceNode(node)">
        <div class="node-panel__section">
          <h4>方法</h4>
          <div v-for="method in node.methods" :key="method.name" class="node-panel__method">
            <span class="node-panel__method-name">{{ method.name }}</span>
            <span class="node-panel__method-sig">
              ({{ method.params.map(p => `${p.name}: ${p.type}`).join(', ') }})
            </span>
          </div>
        </div>
      </template>
    </div>
  </aside>
</template>

<style scoped>
.node-panel {
  width: 280px;
  background: var(--bg-surface);
  border-left: 1px solid var(--border);
  display: flex;
  flex-direction: column;
}

.node-panel__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 16px;
  border-bottom: 1px solid var(--border);
}

.node-panel__title {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-primary);
}

.node-panel__close {
  background: transparent;
  border: none;
  color: var(--text-muted);
  cursor: pointer;
}

.node-panel__body {
  flex: 1;
  overflow-y: auto;
  padding: 16px;
}

.node-panel__section {
  margin-bottom: 20px;
}

.node-panel__section h4 {
  font-size: 12px;
  color: var(--text-muted);
  margin-bottom: 8px;
  text-transform: uppercase;
}

.node-panel__fields {
  width: 100%;
  font-size: 12px;
  border-collapse: collapse;
}

.node-panel__fields th,
.node-panel__fields td {
  padding: 6px 8px;
  text-align: left;
  border-bottom: 1px solid var(--border);
}

.node-panel__extends {
  font-size: 13px;
  color: var(--text-primary);
}

.node-panel__method {
  padding: 8px 0;
  border-bottom: 1px solid var(--border);
}

.node-panel__method-name {
  font-weight: 500;
  color: var(--text-primary);
}

.node-panel__method-sig {
  font-size: 12px;
  color: var(--text-muted);
  margin-left: 8px;
}
</style>
