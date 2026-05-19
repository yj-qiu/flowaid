import { EditorView } from '@codemirror/view'
import { HighlightStyle, syntaxHighlighting } from '@codemirror/language'
import { tags } from '@lezer/highlight'

const darkHighlight = HighlightStyle.define([
  { tag: tags.keyword, color: '#e2b0ff' },
  { tag: tags.typeName, color: '#ffe484' },
  { tag: tags.annotation, color: '#ffe484' },
  { tag: tags.string, color: '#d4f0b0' },
  { tag: tags.number, color: '#ffe484' },
  { tag: tags.bool, color: '#edb66a' },
  { tag: tags.comment, color: '#a3b8d6', fontStyle: 'italic' },
  { tag: tags.punctuation, color: '#e8e8e8' },
  { tag: tags.variableName, color: '#abb2bf' },
  { tag: tags.propertyName, color: '#abb2bf' },
])

const lightHighlight = HighlightStyle.define([
  { tag: tags.keyword, color: '#8250DF' },
  { tag: tags.typeName, color: '#0550AE' },
  { tag: tags.annotation, color: '#953800' },
  { tag: tags.string, color: '#116329' },
  { tag: tags.number, color: '#953800' },
  { tag: tags.bool, color: '#CF222E' },
  { tag: tags.comment, color: '#6E7781', fontStyle: 'italic' },
  { tag: tags.punctuation, color: '#57606A' },
  { tag: tags.variableName, color: '#0F172A' },
  { tag: tags.propertyName, color: '#0F172A' },
])

export const flowaidTheme = (isDark: boolean) => [
  EditorView.theme({
    '&': {
      backgroundColor: 'var(--bg-surface)',
      color: 'var(--text-primary)',
      height: '100%',
    },
    '.cm-scroller': {
      fontFamily: 'var(--font-mono)',
      fontSize: '13px',
      lineHeight: '1.6',
      overflow: 'auto',
    },
    '.cm-content': {
      caretColor: 'var(--accent)',
      padding: '12px 0px',
    },
    '.cm-cursor': {
      borderLeftColor: 'var(--accent)',
      borderLeftWidth: '2px',
    },
    '.cm-gutters': {
      backgroundColor: 'var(--bg-surface)',
      color: 'var(--text-muted)',
      border: 'none',
    },
    '.cm-lineNumbers .cm-gutterElement': {
      padding: '0 12px 0 16px',
      fontSize: '13px',
      lineHeight: '1.6',
      textAlign: 'right',
    },
    '.cm-activeLineGutter': {
      backgroundColor: 'var(--bg-hover)',
    },
    '.cm-activeLine': {
      backgroundColor: 'var(--bg-hover)',
    },
    '&.cm-focused': {
      outline: 'none',
    },
    '.cm-selectionBackground': {
      backgroundColor: 'var(--selection-bg) !important',
    },
    '&.cm-focused .cm-selectionBackground': {
      backgroundColor: 'var(--selection-bg) !important',
    },
  }),
  syntaxHighlighting(isDark ? darkHighlight : lightHighlight),
]
