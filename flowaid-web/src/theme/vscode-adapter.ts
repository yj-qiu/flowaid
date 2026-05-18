interface VSCodeThemeColors {
  [key: string]: string | undefined
}

interface VSCodeTheme {
  colors?: VSCodeThemeColors
  type?: 'dark' | 'light'
}

const varMap: Record<string, string> = {
  'editor.background': '--bg-primary',
  'sideBar.background': '--bg-sidebar',
  'input.background': '--bg-surface',
  'list.hoverBackground': '--bg-hover',
  'sideBar.border': '--border',
  'input.border': '--border',
  'focusBorder': '--accent',
  'editor.foreground': '--text-primary',
  'sideBar.foreground': '--text-muted',
  'editorLineNumber.foreground': '--text-muted',
  'errorForeground': '--red',
  'warningForeground': '--yellow',
  'editorInfo.foreground': '--accent'
}

export function parseVSCodeTheme(json: object): {
  variables: Record<string, string>
  fallbackType: 'dark' | 'light'
} {
  const theme = json as VSCodeTheme
  const variables: Record<string, string> = {}
  const colors = theme.colors || {}

  for (const [vscodeKey, cssVar] of Object.entries(varMap)) {
    const value = colors[vscodeKey]
    if (value && typeof value === 'string') {
      variables[cssVar] = value
    }
  }

  return {
    variables,
    fallbackType: theme.type === 'light' ? 'light' : 'dark'
  }
}
