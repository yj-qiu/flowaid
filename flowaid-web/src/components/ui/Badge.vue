<script setup lang="ts">
withDefaults(defineProps<{
  variant?: 'default' | 'success' | 'danger' | 'warning'
  count?: number
}>(), {
  variant: 'default',
  count: 0
})
</script>

<template>
  <span class="badge" :class="`badge--${variant}`">
    <slot>{{ count }}</slot>
  </span>
</template>

<style scoped>
.badge {
  display: inline-flex;
  align-items: center;
  padding: 2px 6px;
  font-size: 11px;
  font-weight: 500;
  line-height: 1.2;
  border: 1px solid;
  border-radius: var(--radius);
}

.badge--default {
  background: transparent;
  color: var(--text-muted);
  border-color: var(--border);
}

.badge--success {
  background: transparent;
  color: var(--green);
  border-color: var(--green);
}

.badge--danger {
  background: transparent;
  color: var(--red);
  border-color: var(--red);
}

.badge--warning {
  background: transparent;
  color: var(--yellow);
  border-color: var(--yellow);
}
</style>
