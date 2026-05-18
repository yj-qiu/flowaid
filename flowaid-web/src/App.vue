<script setup lang="ts">
import AppLayout from './components/AppLayout.vue'
import { themeManager } from './theme/ThemeManager'

themeManager.setTheme(themeManager.current)
</script>

<template>
  <AppLayout />
</template>
