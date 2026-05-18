<script setup lang="ts">
import { onMounted, onUnmounted } from 'vue'

withDefaults(defineProps<{
  x: number
  y: number
  visible: boolean
}>(), {
  x: 0,
  y: 0,
  visible: false
})

const emit = defineEmits<{
  close: []
}>()

function onDocumentClick() {
  emit('close')
}

onMounted(() => {
  document.addEventListener('click', onDocumentClick)
})

onUnmounted(() => {
  document.removeEventListener('click', onDocumentClick)
})
</script>

<template>
  <Teleport to="body">
    <ul
      v-if="visible"
      class="context-menu"
      :style="{ left: `${x}px`, top: `${y}px` }"
      @click.stop
    >
      <slot />
    </ul>
  </Teleport>
</template>

<style scoped>
.context-menu {
  position: fixed;
  z-index: 2000;
  min-width: 160px;
  background: var(--bg-surface);
  border: 1px solid var(--border);
  list-style: none;
  padding: 4px 0;
  overscroll-behavior: contain;
  touch-action: manipulation;
  border-radius: var(--radius);
}
</style>
