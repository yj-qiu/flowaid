import { useCompilerStore } from '../stores/compiler'
import { compile, plan, generate, generateByFileId, compileAndGenerate } from '../api/compiler'

export function useCompiler() {
  const store = useCompilerStore()

  async function compileProject() {
    store.phase = 'compiling'
    store.sidebarView = 'compile'
    store.compileResult = null
    store.isCompiling = true
    try {
      const result = await compile()
      store.compileResult = result
      store.phase = result.success ? 'compiled' : 'failed'
    } catch (err) {
      store.compileResult = {
        success: false,
        modules: [],
        services: [],
        controllers: [],
        entities: [],
        enums: [],
        utils: [],
        components: [],
        diagnostics: [{ message: '编译请求失败', level: 'ERROR', source: 'system', line: 0, column: 0 }]
      }
      store.phase = 'failed'
    } finally {
      store.isCompiling = false
    }
  }

  async function planProject() {
    store.phase = 'planning'
    store.sidebarView = 'compile'
    store.planResult = null
    try {
      const result = await plan()
      store.planResult = result
      store.phase = result.success ? 'planned' : 'failed'
    } catch (err) {
      store.planResult = { success: false, message: '生成计划请求失败', tasks: [] }
      store.phase = 'failed'
    }
  }

  async function generateProject() {
    store.phase = 'generating'
    store.sidebarView = 'compile'
    store.generateResult = null
    store.isGenerating = true
    try {
      const result = await generate()
      store.generateResult = result
      store.phase = result.success ? 'generated' : 'failed'
    } catch (err) {
      store.generateResult = { success: false, generatedCount: 0, message: '生成请求失败' }
      store.phase = 'failed'
    } finally {
      store.isGenerating = false
    }
  }

  async function generateSingleFile(fileId: string) {
    store.phase = 'generating'
    store.sidebarView = 'compile'
    store.generateResult = null
    store.isGenerating = true
    try {
      const result = await generateByFileId(fileId)
      store.generateResult = result
      store.phase = result.success ? 'generated' : 'failed'
    } catch (err) {
      store.generateResult = { success: false, generatedCount: 0, message: '单个文件生成失败' }
      store.phase = 'failed'
    } finally {
      store.isGenerating = false
    }
  }

  async function compileAndGenerateProject() {
    store.phase = 'compiling'
    store.sidebarView = 'compile'
    store.compileResult = null
    store.generateResult = null
    store.isCompiling = true
    store.isGenerating = true
    try {
      const result = await compileAndGenerate()
      store.generateResult = result
      store.phase = result.success ? 'generated' : 'failed'
    } catch (err) {
      store.generateResult = { success: false, generatedCount: 0, message: '编译并生成请求失败' }
      store.phase = 'failed'
    } finally {
      store.isCompiling = false
      store.isGenerating = false
    }
  }

  return {
    compile: compileProject,
    plan: planProject,
    generate: generateProject,
    generateFile: generateSingleFile,
    compileAndGenerate: compileAndGenerateProject
  }
}