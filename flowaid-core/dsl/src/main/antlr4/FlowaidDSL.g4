/*
 * Flowaid DSL - ANTLR4 Grammar
 * 基于 05_Phase1_Task2_BNF规范_20260427.md
 */

grammar FlowaidDSL;

// ============ 保留字定义（Lexer Rules） ============

// 保留字
MODULE       : 'module';
SERVICES     : 'services';
CONTROLLERS  : 'controllers';
ENTITIES     : 'entities';
UTILS        : 'utils';
COMPONENTS   : 'components';
SERVICE      : 'service';
CONTROLLER   : 'controller';
ENTITY       : 'entity';
ENUM         : 'enum';
UTIL         : 'util';
COMPONENT    : 'component';
METHOD       : 'method';
ENDPOINT     : 'endpoint';
DESCRIPTION  : 'description';
BUSINESS     : 'business';
DELEGATES    : 'delegates';
BASEPATH     : 'basePath';
SUPER        : 'super';
EXTENDS      : 'extends';
LIST         : 'List';
SET          : 'Set';
MAP          : 'Map';
VOID         : 'void';
CALLS        : 'calls';

// 布尔和空字面量
TRUE        : 'true';
FALSE       : 'false';
NULL        : 'null';

// 注解
PATH_VARIABLE    : '@PathVariable';
REQUEST_PARAM    : '@RequestParam';
REQUEST_BODY     : '@RequestBody';
REQUEST_HEADER   : '@RequestHeader';

// HTTP 方法
HTTP_METHOD : GET | POST | PUT | DELETE | PATCH;
GET    : 'GET';
POST   : 'POST';
PUT    : 'PUT';
DELETE : 'DELETE';
PATCH  : 'PATCH';

// 标点符号
LBRACE     : '{';
RBRACE     : '}';
LBRACKET   : '[';
RBRACKET   : ']';
LPAREN     : '(';
RPAREN     : ')';
LT         : '<';
GT         : '>';
COLON      : ':';
SEMICOLON  : ';';
ASSIGN     : '=';
COMMA      : ',';
VLINE      : '|';
DOT        : '.';
QUESTION   : '?';
SLASH      : '/';

// 基础类型（Java 类型名称）
TSTRING      : 'String';
TLONG        : 'Long';
TINTEGER     : 'Integer';
TBOOLEAN     : 'Boolean';
TDOUBLE      : 'Double';
TFLOAT       : 'Float';
TBIGDECIMAL  : 'BigDecimal';
TLOCALDATE   : 'LocalDate';
TLOCALDATETIME : 'LocalDateTime';
TLOCALTIME   : 'LocalTime';
TDATE        : 'Date';
TOBJECT      : 'Object';

// ============ 标识符和字面量（Lexer Rules） ============

// 标识符必须在保留字之后定义（确保保留字优先匹配）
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

// 字符串字面量
StringLiteral
    : '"' (StringChar | EscapeSequence)* '"'
    | '\'' (StringCharSingle | EscapeSequence)* '\''
    ;

fragment StringChar
    : ~["\\]
    ;

fragment StringCharSingle
    : ~['\\]
    ;

fragment EscapeSequence
    : '\\' [\\"nrt]
    ;

// 数字字面量
NumberLiteral
    : IntegerLiteral
    | DecimalLiteral
    ;

IntegerLiteral
    : '-'? [0-9]+
    ;

DecimalLiteral
    : '-'? [0-9]+ '.' [0-9]+
    ;

// 中文和英文词（用于自然语言）
ChineseChar
    : ~[|{}[\](),:;=\t\n\r ]
    ;

EnglishWord
    : [a-zA-Z]+
    ;

// 注释（自动跳过）
COMMENT_LINE
    : '//' ~[\r\n]* -> skip
    ;

COMMENT_BLOCK
    : '/*' .*? '*/' -> skip
    ;

// 空白字符（自动跳过，包括换行）
Whitespace
    : [ \t\n\r]+ -> skip
    ;

// ============ 文件结构规则（Parser Rules） ============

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
    : MODULE Identifier LBRACE moduleBody? RBRACE
    ;

moduleBody
    : (moduleProperty SEMICOLON)+
    ;

moduleProperty
    : descriptionProperty
    | SERVICES COLON LBRACKET identifierList? RBRACKET
    | CONTROLLERS COLON LBRACKET identifierList? RBRACKET
    | ENTITIES COLON LBRACKET identifierList? RBRACKET
    | UTILS COLON LBRACKET identifierList? RBRACKET
    | COMPONENTS COLON LBRACKET identifierList? RBRACKET
    ;

identifierList
    : Identifier (COMMA Identifier)* COMMA?
    ;

// ============ Service 文件 (.fld) ============

serviceFile
    : SERVICE Identifier (EXTENDS Identifier)? LBRACE serviceBody RBRACE
    ;

serviceBody
    : serviceProperty? methodDeclaration*
    ;

serviceProperty
    : servicePropertyContent SEMICOLON
    ;

servicePropertyContent
    : descriptionProperty
    ;

// ============ Controller 文件 (.fld) ============

controllerFile
    : CONTROLLER Identifier LBRACE controllerBody? RBRACE
    ;

controllerBody
    : (controllerProperty | endpointDeclaration)+
    ;

controllerProperty
    : controllerPropertyContent SEMICOLON
    ;

controllerPropertyContent
    : descriptionProperty
    | basePathProperty
    ;

basePathProperty
    : BASEPATH COLON path
    ;

endpointDeclaration
    : ENDPOINT HTTP_METHOD path? LPAREN parameterList? RPAREN COLON returnType (endpointBlock | SEMICOLON)
    ;

endpointBlock
    : LBRACE endpointBody? RBRACE
    ;

endpointBody
    : (endpointProperty SEMICOLON)+
    ;

endpointProperty
    : descriptionProperty
    | delegatesProperty
    ;

delegatesProperty
    : DELEGATES COLON delegateReference
    ;

// ============ Entity 文件 (.fld) ============

entityFile
    : ENTITY Identifier (EXTENDS Identifier)? entityBody
    ;

entityBody
    : LBRACE fieldDeclarationList? RBRACE
    ;

// ============ Enum 文件 (.fld) ============

enumFile
    : ENUM Identifier enumBody
    ;

enumBody
    : LBRACKET enumValueList? RBRACKET
    ;

enumValueList
    : Identifier (COMMA Identifier)* COMMA?
    ;

utilFile
    : UTIL Identifier (EXTENDS Identifier)? LBRACE utilBody RBRACE
    ;

utilBody
    : utilProperty? methodDeclaration*
    ;

utilProperty
    : utilPropertyContent SEMICOLON
    ;

utilPropertyContent
    : descriptionProperty
    ;

// ============ Component 文件 (.fld) ============

componentFile
    : COMPONENT Identifier (EXTENDS Identifier)? LBRACE componentBody RBRACE
    ;

componentBody
    : componentProperty? methodDeclaration*
    ;

componentProperty
    : componentPropertyContent SEMICOLON
    ;

componentPropertyContent
    : descriptionProperty
    ;

// ============ 方法定义 ============

methodDeclaration
    : METHOD Identifier LPAREN parameterList? RPAREN COLON returnType (methodBlock | SEMICOLON)
    ;

methodBlock
    : LBRACE methodBody? RBRACE
    ;

methodBody
    : methodProperty (SEMICOLON methodProperty)* SEMICOLON?
    ;

methodProperty
    : descriptionProperty
    | businessProperty
    | callsProperty
    ;

parameterList
    : parameter (COMMA parameter)* COMMA?
    ;

parameter
    : parameterAnnotation? Identifier COLON parameterType (ASSIGN literal)?
    ;

parameterAnnotation
    : PATH_VARIABLE
    | REQUEST_PARAM
    | REQUEST_BODY
    | REQUEST_HEADER
    ;

parameterType
    : primitiveType
    | entityType
    | enumType
    | definedType
    | listSetGeneric
    | mapGeneric
    ;

returnType
    : primitiveType
    | entityType
    | enumType
    | definedType
    | listSetGeneric
    | mapGeneric
    | VOID
    ;

// ============ 类型系统 ============

primitiveType
    : TSTRING
    | TLONG
    | TINTEGER
    | TBOOLEAN
    | TDOUBLE
    | TFLOAT
    | TBIGDECIMAL
    | TLOCALDATE
    | TLOCALDATETIME
    | TLOCALTIME
    | TDATE
    | TOBJECT
    ;

entityType
    : Identifier entityBody
    | entityBody
    ;

enumType
    : Identifier enumBody
    | enumBody
    ;

definedType
    : Identifier
    ;

genericType
    : listSetGeneric
    | mapGeneric
    | wildcard
    ;

listSetGeneric
    : (LIST | SET) LT typeArgument GT
    ;

mapGeneric
    : MAP LT typeArgument COMMA typeArgument GT
    ;

typeArgument
    : type
    | wildcard
    ;

wildcard
    : QUESTION (EXTENDS | SUPER)? type
    ;

fieldDeclarationList
    : (fieldDeclaration SEMICOLON)+
    ;

fieldDeclaration
    : Identifier COLON fieldType (ASSIGN literal)?
    ;

fieldType
    : primitiveType
    | entityType
    | enumType
    | definedType
    | genericType
    ;

type
    : primitiveType
    | entityType
    | enumType
    | definedType
    | genericType
    ;

// ============ 属性定义 ============

descriptionProperty
    : DESCRIPTION COLON StringLiteral
    ;

businessProperty
    : BUSINESS COLON StringLiteral
    ;

callsProperty
    : CALLS COLON LBRACKET callReferenceList? RBRACKET
    ;

callReferenceList
    : callReference (COMMA callReference)* COMMA?
    ;

// ============ HTTP 路径 ============

path
    : SLASH (Identifier | pathSegment) (SLASH (Identifier | pathSegment))*
    ;

pathSegment
    : LBRACE Identifier RBRACE
    ;

// ============ 引用类型 ============

delegateReference
    : Identifier DOT Identifier
    ;

callReference
    : Identifier DOT Identifier (DOT Identifier)?  // 两段：本模块；三段：外部模块
    ;

enumReference
    : Identifier DOT Identifier
    ;

// ============ 字面量 ============

literal
    : StringLiteral
    | NumberLiteral
    | booleanLiteral
    | nullLiteral
    | enumReference
    ;

booleanLiteral
    : TRUE
    | FALSE
    ;

nullLiteral
    : NULL
    ;
