export type ThemeName = 'dark' | 'light'

export type ThemeMode = ThemeName | 'system'

export interface ThemeDefinition {
  name: ThemeName
  label: string
  variables: Record<string, string>
}
