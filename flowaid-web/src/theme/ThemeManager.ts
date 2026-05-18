import type { ThemeName, ThemeMode, ThemeDefinition } from './types'
import { builtinThemes, themeMap } from './themes'
import { parseVSCodeTheme } from './vscode-adapter'
import { ref, type Ref } from 'vue'

const STORAGE_KEY = 'flowaid-theme'

function resolveSystemTheme(): ThemeName {
  return window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light'
}

class ThemeManager {
  selectedMode: Ref<ThemeMode> = ref('dark')
  private mediaQuery: MediaQueryList | null = null
  private mediaQueryHandler: (() => void) | null = null

  constructor() {
    const saved = localStorage.getItem(STORAGE_KEY)
    if (saved === 'light' || saved === 'dark' || saved === 'system') {
      this.applyMode(saved as ThemeMode)
    } else {
      this.applyMode('dark')
    }
  }

  get current(): ThemeName {
    if (this.selectedMode.value === 'system') {
      return resolveSystemTheme()
    }
    return this.selectedMode.value
  }

  setTheme(mode: ThemeMode): void {
    this.applyMode(mode)
    localStorage.setItem(STORAGE_KEY, mode)
  }

  toggle(): void {
    const next = this.current === 'dark' ? 'light' : 'dark'
    this.applyMode(next)
    localStorage.setItem(STORAGE_KEY, next)
  }

  importFromVSCode(json: object): void {
    const { variables, fallbackType } = parseVSCodeTheme(json)

    const root = document.documentElement
    for (const [key, value] of Object.entries(variables)) {
      root.style.setProperty(key, value)
    }

    root.dataset.theme = fallbackType
    root.style.colorScheme = fallbackType
    this.selectedMode.value = fallbackType
    localStorage.setItem(STORAGE_KEY, fallbackType)
  }

  private applyMode(mode: ThemeMode): void {
    this.selectedMode.value = mode
    this.unlistenSystem()

    if (mode === 'system') {
      this.applyTheme(resolveSystemTheme())
      this.listenSystem()
    } else {
      this.applyTheme(mode)
    }
  }

  private applyTheme(name: ThemeName): void {
    const root = document.documentElement
    root.dataset.theme = name
    root.style.colorScheme = name

    const theme = themeMap[name]
    if (theme) {
      for (const [key, value] of Object.entries(theme.variables)) {
        root.style.setProperty(key, value)
      }
    }
  }

  private listenSystem(): void {
    this.mediaQuery = window.matchMedia('(prefers-color-scheme: dark)')
    this.mediaQueryHandler = () => {
      if (this.selectedMode.value === 'system') {
        this.applyTheme(resolveSystemTheme())
      }
    }
    this.mediaQuery.addEventListener('change', this.mediaQueryHandler)
  }

  private unlistenSystem(): void {
    if (this.mediaQuery && this.mediaQueryHandler) {
      this.mediaQuery.removeEventListener('change', this.mediaQueryHandler)
      this.mediaQuery = null
      this.mediaQueryHandler = null
    }
  }

  getBuiltinThemes(): ThemeDefinition[] {
    return builtinThemes
  }
}

export const themeManager = new ThemeManager()
