import type { ThemeDefinition } from './types'

export const darkTheme: ThemeDefinition = {
  name: 'dark',
  label: '暗色',
  variables: {
    '--bg-primary': '#1e1e1e',
    '--bg-desktop': '#121213',
    '--bg-sidebar': '#252526',
    '--bg-surface': '#1e1e1e',
    '--bg-hover': '#2a2d2e',
    '--border': '#3c3f41',
    '--accent': '#4e9eff',
    '--text-primary': '#abb2bf',
    '--text-muted': '#7d8799',
    '--font-body': 'system-ui, -apple-system, sans-serif',
    '--green': '#98c379',
    '--red': '#e06c75',
    '--yellow': '#e5c07b',
    '--selection-bg': '#2D5C9B',
    '--syntax-keyword': '#e2b0ff',
    '--syntax-type': '#ffe484',
    '--syntax-annotation': '#ffe484',
    '--syntax-string': '#d4f0b0',
    '--syntax-number': '#ffe484',
    '--syntax-bool': '#edb66a',
    '--syntax-comment': '#a3b8d6',
    '--syntax-punctuation': '#e8e8e8',
  }
}

export const lightTheme: ThemeDefinition = {
  name: 'light',
  label: '亮色',
  variables: {
    '--bg-primary': '#FFFFFF',
    '--bg-desktop': '#cbcbcb98',
    '--bg-sidebar': '#F1F5F9',
    '--bg-surface': '#FFFFFF',
    '--bg-hover': '#E2E8F0',
    '--border': '#CBD5E1',
    '--accent': '#3B82F6',
    '--text-primary': '#0F172A',
    '--text-muted': '#64748B',
    '--font-body': 'system-ui, -apple-system, sans-serif',
    '--green': '#16A34A',
    '--red': '#DC2626',
    '--yellow': '#CA8A04',
    '--selection-bg': 'rgba(37, 99, 235, 0.2)',
    '--syntax-keyword': '#8250DF',
    '--syntax-type': '#0550AE',
    '--syntax-annotation': '#953800',
    '--syntax-string': '#116329',
    '--syntax-number': '#953800',
    '--syntax-bool': '#CF222E',
    '--syntax-comment': '#6E7781',
    '--syntax-punctuation': '#57606A',
  }
}

export const builtinThemes: ThemeDefinition[] = [darkTheme, lightTheme]

export const themeMap: Record<string, ThemeDefinition> = {
  dark: darkTheme,
  light: lightTheme
}
