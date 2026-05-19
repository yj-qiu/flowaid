import { StreamLanguage } from '@codemirror/language'

export const flowaidLanguage = StreamLanguage.define({
  token(stream) {
    // 跳过空白
    if (stream.eatSpace()) return null

    // 注释：单行
    if (stream.match('//')) {
      stream.skipToEnd()
      return 'comment'
    }

    // 注释：多行
    if (stream.match('/*')) {
      while (!stream.match('*/')) {
        stream.next()
      }
      return 'comment'
    }

    // 字符串字面量
    if (stream.match(/^"(?:[^"\\]|\\.)*"/)) return 'string'
    if (stream.match(/^'(?:[^'\\]|\\.)*'/)) return 'string'

    // 数字
    if (stream.match(/^-?\d+\.?\d*/)) return 'number'

    // 布尔和空
    if (stream.match(/^(?:true|false|null)\b/)) return 'bool'

    // 注解
    if (stream.match(/^@(?:PathVariable|RequestParam|RequestBody|RequestHeader)\b/)) {
      return 'annotation'
    }

    // HTTP 方法
    if (stream.match(/^(?:GET|POST|PUT|DELETE|PATCH)\b/)) return 'keyword'

    // 关键字
    if (stream.match(/^(?:module|services|controllers|entities|utils|components)\b/)) {
      return 'keyword'
    }
    if (stream.match(/^(?:service|controller|entity|enum|util|component)\b/)) {
      return 'keyword'
    }
    if (stream.match(/^(?:method|endpoint|description|business|delegates|basePath|super|extends|calls)\b/)) {
      return 'keyword'
    }

    // 类型
    if (stream.match(/^(?:String|Long|Integer|Boolean|Double|Float|BigDecimal|LocalDate|LocalDateTime|LocalTime|Date|Object|List|Set|Map|void)\b/)) {
      return 'typeName'
    }

    // 标识符
    if (stream.match(/^[a-zA-Z_$][a-zA-Z0-9_$]*/)) {
      return null // 让默认样式处理
    }

    // 标点符号
    if (stream.match(/^[{}()\[\]:;,.|]/)) return 'punctuation'

    // 其他
    stream.next()
    return null
  }
})
