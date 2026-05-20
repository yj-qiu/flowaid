<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { Play, Sparkles, ChevronRight, Check } from 'lucide-vue-next'
import Button from './ui/Button.vue'
import { useCompilerStore } from '../stores/compiler'
import { useCompiler } from '../composables/useCompiler'
import { themeManager } from '../theme/ThemeManager'

const compilerStore = useCompilerStore()
const { compile: doCompile, plan: doPlan, generate: doGenerate, compileAndGenerate: doCompileAndGenerate } = useCompiler()
const activeMenu = ref<string | null>(null)
const activeSubmenu = ref<string | null>(null)

interface MenuItem {
  label?: string
  action?: () => void
  checked?: boolean | (() => boolean)
  divider?: boolean
  children?: MenuItem[]
}

interface MenuGroup {
  label: string
  items: MenuItem[]
}

const menus: MenuGroup[] = [
  { label: '文件', items: [] },
  { label: '编辑', items: [] },
  { label: '视图', items: [] },
  {
      label: '编译',
      items: [
        {
          label: '编译',
          action: () => doCompile()
        },
        {
          label: '计划',
          action: () => doPlan()
        },
        {
          label: '生成',
          action: () => doGenerate()
        },
        { divider: true },
        {
          label: '编译并生成',
          action: () => doCompileAndGenerate()
        }
      ]
    },
  {
    label: '设置',
    items: [
      {
        label: '主题',
        children: [
          {
            label: 'Flowaid Dark',
            checked: () => themeManager.selectedMode.value === 'dark',
            action: () => themeManager.setTheme('dark')
          },
          {
            label: 'Flowaid Light',
            checked: () => themeManager.selectedMode.value === 'light',
            action: () => themeManager.setTheme('light')
          },
          { divider: true },
          {
            label: '跟随系统',
            checked: () => themeManager.selectedMode.value === 'system',
            action: () => themeManager.setTheme('system')
          }
        ]
      }
    ]
  },
  { label: '帮助', items: [] }
]

function toggleMenu(menuLabel: string) {
  activeMenu.value = activeMenu.value === menuLabel ? null : menuLabel
}

function onMenuHover(menuLabel: string) {
  if (activeMenu.value !== null) {
    activeMenu.value = menuLabel
  }
}

function handleItemClick(item: MenuItem) {
  if (item.action && !item.children) {
    item.action()
    activeMenu.value = null
    activeSubmenu.value = null
  }
}

function onDocumentClick(e: MouseEvent) {
  const target = e.target as HTMLElement
  if (!target.closest('.menubar')) {
    activeMenu.value = null
  }
}

onMounted(() => {
  document.addEventListener('click', onDocumentClick)
})

onUnmounted(() => {
  document.removeEventListener('click', onDocumentClick)
})
</script>

<template>
  <div class="menubar">
    <div class="menubar__spacer"></div>
    <div class="menubar__left">
      <div
        v-for="menu in menus"
        :key="menu.label"
        class="menubar__item"
        :class="{ 'menubar__item--active': activeMenu === menu.label }"
        @click.stop="toggleMenu(menu.label)"
        @mouseenter="onMenuHover(menu.label)"
      >
        <span class="menubar__label">{{ menu.label }}</span>
        <div v-if="activeMenu === menu.label && menu.items.length > 0" class="menubar__dropdown">
          <template v-for="item in menu.items" :key="item.label">
            <div v-if="item.divider" class="menubar__divider"></div>
            <div
              v-else-if="item.children"
              class="menubar__dropdown-item menubar__dropdown-item--sub"
              @mouseenter="activeSubmenu = item.label ?? null"
              @mouseleave="activeSubmenu = null"
            >
              <span>{{ item.label }}</span>
              <ChevronRight :size="10" class="menubar__arrow-icon" />
              <div v-if="activeSubmenu === item.label" class="menubar__submenu">
                <template v-for="sub in item.children" :key="sub.label">
                  <div v-if="sub.divider" class="menubar__divider"></div>
                  <div
                    v-else
                    class="menubar__dropdown-item"
                    :class="{ 'menubar__dropdown-item--checked': typeof sub.checked === 'function' ? sub.checked() : sub.checked }"
                    @click.stop="handleItemClick(sub)"
                  >
                    <span class="menubar__check">
                      <Check v-if="typeof sub.checked === 'function' ? sub.checked() : sub.checked" :size="12" />
                    </span>
                    <span>{{ sub.label }}</span>
                  </div>
                </template>
              </div>
            </div>
            <div
              v-else
              class="menubar__dropdown-item"
              @click.stop="handleItemClick(item)"
            >
              <span>{{ item.label }}</span>
            </div>
          </template>
        </div>
      </div>
    </div>
    <div class="menubar__right">
      <Button
        variant="ghost"
        size="sm"
        :loading="compilerStore.isCompiling"
        @click="doCompile"
      >
        <Play :size="13" />
        编译
      </Button>
      <Button
        variant="success"
        size="sm"
        :loading="compilerStore.isGenerating"
        @click="doCompileAndGenerate"
      >
        <Sparkles :size="13" />
        编译并生成
      </Button>
    </div>
  </div>
</template>

<style scoped>
.menubar {
  display: grid;
  grid-template-columns: 48px var(--sidebar-width) 1fr auto;
  height: var(--toolbar-height);
  background: var(--bg-primary);
  border-bottom: 1px solid var(--border);
  flex-shrink: 0;
  user-select: none;
  padding-right: 48px;
}

.menubar__spacer {
  grid-column: 1;
}

.menubar__left {
  grid-column: 2;
  display: flex;
  align-items: center;
  height: 100%;
}

.menubar__right {
  grid-column: 4;
  display: flex;
  align-items: center;
  gap: 4px;
}

.menubar__item {
  position: relative;
  height: 100%;
  display: flex;
  align-items: center;
  cursor: pointer;
}

.menubar__item--active {
  background: var(--bg-hover);
}

.menubar__label {
  padding: 0 10px;
  font-size: 13px;
  color: var(--text-primary);
  line-height: var(--toolbar-height);
  white-space: nowrap;
}

.menubar__item:hover {
  background: var(--bg-hover);
}

.menubar__dropdown {
  position: absolute;
  top: 100%;
  left: 0;
  min-width: 220px;
  background: var(--bg-surface);
  border: 1px solid var(--border);
  box-shadow: 0 8px 24px rgba(0,0,0,0.4);
  z-index: 2000;
  padding: 4px 0;
}

.menubar__dropdown-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 4px 16px;
  font-size: 12px;
  color: var(--text-primary);
  cursor: pointer;
  white-space: nowrap;
}

.menubar__dropdown-item:hover {
  background: var(--bg-hover);
}

.menubar__dropdown-item--checked {
  color: var(--accent);
}

.menubar__dropdown-item--sub {
  position: relative;
  justify-content: space-between;
}

.menubar__arrow-icon {
  color: var(--text-muted);
  flex-shrink: 0;
}

.menubar__check {
  width: 16px;
  display: flex;
  align-items: center;
  color: var(--accent);
}

.menubar__submenu {
  position: absolute;
  left: 100%;
  top: -4px;
  min-width: 200px;
  background: var(--bg-surface);
  border: 1px solid var(--border);
  box-shadow: 0 8px 24px rgba(0,0,0,0.4);
  padding: 4px 0;
}

.menubar__divider {
  height: 1px;
  background: var(--border);
  margin: 4px 0;
}
</style>
