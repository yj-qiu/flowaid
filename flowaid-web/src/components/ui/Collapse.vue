<script setup lang="ts">
withDefaults(defineProps<{
  title?: string
}>(),
{ title: '' })
</script>

<template>
  <details class="collapse">
    <summary class="collapse-header">
      <span class="collapse-arrow">▸</span>
      <slot name="header">{{ title }}</slot>
    </summary>
    <div class="collapse-body">
      <slot />
    </div>
  </details>
</template>

<style scoped>
.collapse {
  border: 1px solid var(--border);
  border-radius: var(--radius);
}

.collapse-header {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 10px;
  cursor: pointer;
  font-size: 12px;
  font-weight: 500;
  user-select: none;
}

.collapse-header::-webkit-details-marker {
  display: none;
}

.collapse[open] .collapse-arrow {
  transform: rotate(90deg);
}

.collapse-arrow {
  transition: transform 150ms;
  color: var(--text-muted);
  font-size: 10px;
}

.collapse-body {
  padding: 8px 12px;
  border-top: 1px solid var(--border);
}
</style>
