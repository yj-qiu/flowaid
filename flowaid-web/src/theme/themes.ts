import type { ThemeDefinition } from './types'

export const darkTheme: ThemeDefinition = {
  name: 'dark',
  label: '暗色',
  variables: {
    '--bg-primary': '#0F172A',
    '--bg-sidebar': '#1E293B',
    '--bg-surface': '#1E293B',
    '--bg-hover': '#334155',
    '--border': '#334155',
    '--accent': '#3B82F6',
    '--text-primary': '#F8FAFC',
    '--text-muted': '#94A3B8',
    '--green': '#22C55E',
    '--red': '#EF4444',
    '--yellow': '#EAB308'
  }
}

export const lightTheme: ThemeDefinition = {
  name: 'light',
  label: '亮色',
  variables: {
    '--bg-primary': '#FFFFFF',
    '--bg-sidebar': '#F1F5F9',
    '--bg-surface': '#FFFFFF',
    '--bg-hover': '#E2E8F0',
    '--border': '#CBD5E1',
    '--accent': '#3B82F6',
    '--text-primary': '#0F172A',
    '--text-muted': '#64748B',
    '--green': '#16A34A',
    '--red': '#DC2626',
    '--yellow': '#CA8A04'
  }
}

export const builtinThemes: ThemeDefinition[] = [darkTheme, lightTheme]

export const themeMap: Record<string, ThemeDefinition> = {
  dark: darkTheme,
  light: lightTheme
}
