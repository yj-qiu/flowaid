/*
 * Flowaid DSL - ANTLR4 Grammar
 * 基于 05_Phase1_Task2_BNF规范_20260427.md
 * 生成日期: 2026-04-27
 */

grammar Flowaid;

// ============ 文件结构规则 ============

flowaidFile
    : moduleFile
    | serviceFile
    | controllerFile
    | entityFile
    | enumFile
    | utilFile
    | componentFile
    ;

// ============ 模块文件 (.module) ============

moduleFile
    : 'module' identifier '{' moduleBody? '}'
    ;

moduleBody
    : moduleProperty (SEPARATOR moduleProperty)*
    ;

moduleProperty
    : 'description' ':' stringLiteral
    | 'services' ':' '[' identifierList? ']'
    | 'controllers' ':' '[' identifierList? ']'
    | 'entities' ':' '[' identifierList? ']'
    ;

identifierList
    : identifier (SEPARATOR identifier)*
    ;

// ============ Service 文件 (.fld) ============

serviceFile
    : 'service' identifier ('extends' identifier)? '{' serviceBody? '}'
    ;

serviceBody
    : serviceProperty (SEPARATOR serviceProperty)*
    ;

serviceProperty
    : descriptionProperty
    | methodDeclaration
    ;

// ============ Controller 文件 (.fld) ============

controllerFile
    : 'controller' identifier '{' controllerBody? '}'
    ;

controllerBody
    : controllerProperty (SEPARATOR controllerProperty)*
    ;

controllerProperty
    : descriptionProperty
    | basePathProperty
    | endpointDeclaration
    ;

basePathProperty
    : 'basePath' ':' stringLiteral
    ;

endpointDeclaration
    : 'endpoint' httpMethod path '(' parameterList? ')' ':' returnType endpointBlock
    ;

endpointDeclarationList
    : endpointDeclaration (SEPARATOR endpointDeclaration)*
    ;

endpointBlock
    : '{' endpointBody '}'
    ;

endpointBody
    : descriptionProperty? SEPARATOR? 'delegates' ':' delegateReference
    ;

delegateReference
    : identifier '.' identifier
    ;

// ============ Entity 文件 (.fld) ============

entityFile
    : 'entity' identifier ('extends' identifier)? ':' inlineDto
    ;

// ============ Enum 文件 (.fld) ============

enumFile
    : 'enum' identifier ':' enumValues
    ;

enumValues
    : '[' enumValueList ']'
    ;

enumValueList
    : identifier (SEPARATOR identifier)*
    ;

// ============ Util 文件 (.fld) ============

utilFile
    : 'util' identifier ('extends' identifier)? '{' utilBody? '}'
    ;

utilBody
    : utilProperty (SEPARATOR utilProperty)*
    ;

utilProperty
    : descriptionProperty
    | methodDeclaration
    ;

// ============ Component 文件 (.fld) ============

componentFile
    : 'component' identifier ('extends' identifier)? '{' componentBody? '}'
    ;

componentBody
    : componentProperty (SEPARATOR componentProperty)*
    ;

componentProperty
    : descriptionProperty
    | methodDeclaration
    ;

// ============ 方法定义 ============

methodDeclaration
    : 'method' identifier '(' parameterList? ')' ':' returnType methodBlock?
    ;

methodBlock
    : '{' methodBody? '}'
    ;

methodBody
    : methodProperty (SEPARATOR methodProperty)*
    ;

methodProperty
    : descriptionProperty
    | businessProperty
    | callsProperty
    ;

parameterList
    : parameter (',' parameter)*
    ;

parameter
    : identifier ':' parameterType ( '=' literal)?
    | parameterAnnotation identifier ':' parameterType ( '=' literal)?
    ;

parameterAnnotation
    : '@PathVariable'
    | '@RequestParam'
    | '@RequestBody'
    | '@RequestHeader'
    ;

parameterType
    : primitiveType
    | entityType
    | genericType
    | arrayType
    | inlineDto
    ;

returnType
    : primitiveType
    | entityType
    | genericType
    | arrayType
    | inlineDto
    | inlineDtoNamed
    | 'void'
    ;

// ============ 类型系统 ============

primitiveType
    : 'String'
    | 'Long'
    | 'Integer'
    | 'Boolean'
    | 'Double'
    | 'Float'
    | 'BigDecimal'
    | 'LocalDate'
    | 'LocalDateTime'
    | 'LocalTime'
    | 'Date'
    | 'Object'
    | 'void'
    ;

entityType
    : identifier
    ;

genericType
    : listSetGeneric
    | mapGeneric
    | wildcard
    ;

listSetGeneric
    : ('List' | 'Set') '<' typeArgument '>'
    ;

mapGeneric
    : 'Map' '<' typeArgument ',' typeArgument '>'
    ;

typeArgument
    : type
    | wildcard
    ;

wildcard
    : '?' ('extends' | 'super')? type
    ;

arrayType
    : (primitiveType | entityType | identifier) '[' ']'
    ;

inlineDto
    : '{' fieldDeclarationList? '}'
    ;

inlineDtoNamed
    : identifier ':' '{' fieldDeclarationList? '}'
    ;

fieldDeclarationList
    : fieldDeclaration (SEPARATOR fieldDeclaration)*
    ;

fieldDeclaration
    : identifier ':' fieldType ('=' literal)?
    ;

fieldType
    : primitiveType
    | entityType
    | genericType
    | arrayType
    | inlineDto
    ;

type
    : primitiveType
    | entityType
    | genericType
    | arrayType
    | inlineDto
    ;

// ============ 属性定义 ============

descriptionProperty
    : 'description' ':' stringLiteral
    ;

businessProperty
    : 'business' ':' stringLiteral
    ;

callsProperty
    : 'calls' ':' '[' callReferenceList? ']'
    ;

callReferenceList
    : callReference (SEPARATOR callReference)*
    ;

callReference
    : '|' naturalLanguage '|'
    | '||' naturalLanguage '||'
    ;

naturalLanguage
    : (ChineseChar | EnglishWord | Whitespace)+
    ;

// ============ HTTP 方法和路径 ============

httpMethod
    : 'GET'
    | 'POST'
    | 'PUT'
    | 'DELETE'
    | 'PATCH'
    ;

path
    : '/' pathSegment ('/' pathSegment)*
    ;

pathSegment
    : identifier
    | '{' identifier '}'
    ;

// ============ 字面量 ============

literal
    : stringLiteral
    | numberLiteral
    | booleanLiteral
    | nullLiteral
    ;

stringLiteral
    : '"' (StringChar | EscapeSequence)* '"'
    | '\'' (StringCharSingle | EscapeSequence)* '\''
    ;

StringChar
    : ~["\\]
    ;

StringCharSingle
    : ~['\\]
    ;

EscapeSequence
    : '\\' [\\"nrt]
    ;

numberLiteral
    : integerLiteral
    | decimalLiteral
    ;

integerLiteral
    : '-'? Digit+
    ;

decimalLiteral
    : '-'? Digit+ '.' Digit+
    ;

booleanLiteral
    : 'true'
    | 'false'
    ;

nullLiteral
    : 'null'
    ;

// ============ 标识符 ============

identifier
    : Identifier
    ;

Identifier
    : JavaIdentifierStart JavaIdentifierPart*
    ;

fragment JavaIdentifierStart
    : [a-zA-Z]
    | '_'
    | '$'
    ;

fragment JavaIdentifierPart
    : JavaIdentifierStart
    | [0-9]
    ;

fragment Digit
    : [0-9]
    ;

fragment ChineseChar
    : ~[|{}[\](),:;=\s]
    ;

fragment EnglishWord
    : [a-zA-Z]+
    ;

// ============ 注释 ============

COMMENT
    : '//' ~[\r\n]*
    | '/*' .*? '*/'
    -> channel(HIDDEN)
    ;

// ============ 分隔符（支持逗号或换行） ============

SEPARATOR
    : ','
    | '\n'
    | '\r'
    | '\r\n'
    -> channel(HIDDEN)
    ;

// ============ 空白字符 ============

Whitespace
    : [ \t\n\r]+
    -> channel(HIDDEN)
    ;
