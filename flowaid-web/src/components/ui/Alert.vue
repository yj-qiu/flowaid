<script setup lang="ts">
withDefaults(defineProps<{
  variant?: 'success' | 'danger' | 'warning' | 'info'
}>(), {
  variant: 'info'
})
</script>

<template>
  <div class="alert" :class="`alert--${variant}`">
    <slot />
  </div>
</template>

<style scoped>
.alert {
  padding: 8px 12px;
  font-size: 12px;
  border: 1px solid;
  border-radius: var(--radius);
}

.alert--info {
  background: transparent;
  color: var(--accent);
  border-color: var(--accent);
}

.alert--success {
  background: transparent;
  color: var(--green);
  border-color: var(--green);
}

.alert--danger {
  background: transparent;
  color: var(--red);
  border-color: var(--red);
}

.alert--warning {
  background: transparent;
  color: var(--yellow);
  border-color: var(--yellow);
}
</style>
