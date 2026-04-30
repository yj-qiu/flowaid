package com.flowaid.core.dsl.parser;

import com.flowaid.core.dsl.antlr4.FlowaidDSLBaseVisitor;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.*;
import com.flowaid.core.dsl.model.EnumType;
import com.flowaid.core.dsl.model.type.*;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

public class FlowaidDSLVisitorImpl extends FlowaidDSLBaseVisitor<FlowaidFile> {

    /**
     * 核心入口，负责解析各种文件
     *
     * @param ctx the parse tree
     * @return 解析出的Model类
     */
    @Override
    public FlowaidFile visitFlowaidFile(FlowaidDSLParser.FlowaidFileContext ctx) {
        if (ctx.moduleFile() != null)
            return visitModuleFile(ctx.moduleFile());
        if (ctx.serviceFile() != null)
            return visitServiceFile(ctx.serviceFile());
        if (ctx.entityFile() != null)
            return visitEntityFile(ctx.entityFile());
        if (ctx.controllerFile() != null)
            return visitControllerFile(ctx.controllerFile());
        if (ctx.enumFile() != null)
            return visitEnumFile(ctx.enumFile());
        if (ctx.utilFile() != null)
            return visitUtilFile(ctx.utilFile());
        if (ctx.componentFile() != null)
            return visitComponentFile(ctx.componentFile());
        throw new IllegalStateException("Unknown file type");

    }

    /**
     * 访问模块文件xxx.module
     *
     * @param ctx the parse tree
     * @return 模块文件对象
     */
    @Override
    public ModuleFile visitModuleFile(FlowaidDSLParser.ModuleFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier().getText();

        // 2. 解析moduleBody
        Description description = null;
        List<String> services = null;
        List<String> controllers = null;
        List<String> entities = null;
        if (ctx.moduleBody() != null) {
            for (var prop : ctx.moduleBody().moduleProperty()) {
                // 2.1 解析description
                if (prop.descriptionProperty() != null) {
                    if (description != null) {
                        throw new DslException(
                                "Duplicate description in module '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    description = new Description(prop.descriptionProperty().StringLiteral().getText());
                }

                // 2.2 解析services
                if (prop.SERVICES() != null && prop.identifierList() != null) {
                    if (services != null) {
                        throw new DslException(
                                "Duplicate services in module '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    services = prop.identifierList().Identifier().stream()
                            .map(TerminalNode::getText)
                            .toList();
                }

                // 2.3 解析controllers
                if (prop.CONTROLLERS() != null && prop.identifierList() != null) {
                    if (controllers != null) {
                        throw new DslException(
                                "Duplicate controllers in module '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    controllers = prop.identifierList().Identifier().stream()
                            .map(TerminalNode::getText)
                            .toList();
                }

                // 2.4 解析entities
                if (prop.ENTITIES() != null && prop.identifierList() != null) {
                    if (entities != null) {
                        throw new DslException(
                                "Duplicate entities in module '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    entities = prop.identifierList().Identifier().stream()
                            .map(TerminalNode::getText)
                            .toList();
                }
            }
        }
        return new ModuleFile(identifier, description, services, controllers, entities);
    }

    /**
     * 解析service文件
     *
     * @param ctx the parse tree
     * @return service文件对象
     */
    @Override
    public ServiceFile visitServiceFile(FlowaidDSLParser.ServiceFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier(0).getText();

        // 2. 解析extends
        String extends_ = null;
        if (ctx.EXTENDS() != null) {
            extends_ = ctx.Identifier(1).getText();
        }

        // 3. 解析serviceBody
        Description description = null;
        List<MethodDeclaration> methods = null;
        var body = ctx.serviceBody();
        if (body != null) {
            // 3.1 解析description
            if (body.serviceProperty() != null) {
                description = new Description(body.serviceProperty().getText());
            }

            // 3.2 解析methodDeclaration
            methods = new ArrayList<>(body.methodDeclaration().size());
            for (var method : body.methodDeclaration()) {
                methods.add(parseMethodDeclaration(method));
            }
        }

        return new ServiceFile(identifier, extends_, description, methods);
    }

    @Override
    public FlowaidFile visitControllerFile(FlowaidDSLParser.ControllerFileContext ctx) {
        // 1. 获取identifier
        String identifier = ctx.Identifier().getText();

        // 2. 解析controllerBody
        var body = ctx.controllerBody();
        Description description = null;
        Path basePath = null;
        List<EndpointDeclaration> endpoints = null;
        if (body != null) {
            // 2.1 解析controllerProperty
            for (var prop : body.controllerProperty()) {
                var content = prop.controllerPropertyContent();

                // 2.1.1 解析description
                if (content.descriptionProperty() != null) {
                    if (description != null) {
                        throw new DslException(
                                "Duplicate description in controller '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    description = new Description(content.descriptionProperty().getText());
                }

                // 2.1.2 解析basePath
                if (content.basePathProperty() != null) {
                    if (basePath != null) {
                        throw new DslException(
                                "Duplicate bathPath in controller '" + identifier + "'",
                                prop.getStart().getLine(),
                                prop.getStart().getCharPositionInLine());
                    }
                    basePath = parsePath(content.basePathProperty().path());
                }
            }

            // 2.2 解析endpointDeclaration
            endpoints = new ArrayList<>(body.endpointDeclaration().size());
            for (var endpoint : body.endpointDeclaration()) {
                endpoints.add(parseEndpointDeclaration(endpoint));
            }
        }

        return new ControllerFile(identifier, description, basePath, endpoints);
    }

    @Override
    public FlowaidFile visitEntityFile(FlowaidDSLParser.EntityFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier(0).getText();

        // 2. 解析extends
        String extends_ = null;
        if (ctx.EXTENDS() != null) {
            extends_ = ctx.Identifier(1).getText();
        }

        // 3. 解析entityBody
        List<FieldDeclaration> entityBody = new ArrayList<>();
        var body = ctx.entityBody();
        if (body.fieldDeclarationList() != null) {
            entityBody = parseFieldDeclarationList(body.fieldDeclarationList());
        }

        return new EntityFile(identifier, extends_, entityBody);
    }

    @Override
    public FlowaidFile visitEnumFile(FlowaidDSLParser.EnumFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier().getText();

        // 2. 解析enumBody
        List<String> enumBody = new ArrayList<>();
        var body = ctx.enumBody();
        if (body.enumValueList() != null) {
            var list = body.enumValueList();
            for (var enumValue : list.Identifier()) {
                enumBody.add(enumValue.getText());
            }
        }

        return new EnumFile(identifier, enumBody);
    }

    @Override
    public FlowaidFile visitUtilFile(FlowaidDSLParser.UtilFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier(0).getText();

        // 2. 解析extends
        String extends_ = null;
        if (ctx.EXTENDS() != null) {
            extends_ = ctx.Identifier(1).getText();
        }

        // 3. 解析utilBody
        Description description = null;
        List<MethodDeclaration> methods = null;
        var body = ctx.utilBody();
        if (body != null) {
            // 3.1 解析description
            if (body.utilProperty() != null) {
                description = new Description(body.utilProperty().getText());
            }

            // 3.2 解析methodDeclaration
            methods = new ArrayList<>(body.methodDeclaration().size());
            for (var method : body.methodDeclaration()) {
                methods.add(parseMethodDeclaration(method));
            }
        }
        return new UtilFile(identifier, extends_, description, methods);
    }

    @Override
    public FlowaidFile visitComponentFile(FlowaidDSLParser.ComponentFileContext ctx) {
        // 1. 获取标识符
        String identifier = ctx.Identifier(0).getText();

        // 2. 解析extends
        String extends_ = null;
        if (ctx.EXTENDS() != null) {
            extends_ = ctx.Identifier(1).getText();
        }

        // 3. 解析componentBody
        Description description = null;
        List<MethodDeclaration> methods = null;
        var body = ctx.componentBody();
        if (body != null) {
            // 3.1 解析description
            if (body.componentProperty() != null) {
                description = new Description(body.componentProperty().getText());
            }

            // 3.2 解析methodDeclaration
            methods = new ArrayList<>(body.methodDeclaration().size());
            for (var method : body.methodDeclaration()) {
                methods.add(parseMethodDeclaration(method));
            }
        }
        return new ComponentFile(identifier, extends_, description, methods);
    }

    /**
     * 解析函数声明
     *
     * @param ctx the parse tree
     * @return 函数声明对象
     */
    private MethodDeclaration parseMethodDeclaration(FlowaidDSLParser.MethodDeclarationContext ctx) {
        // 1. 获取identifier
        String identifier = ctx.Identifier().getText();

        // 2. 解析parameterList
        List<Parameter> parameterList = null;
        if (ctx.parameterList() != null) {
            parameterList = parseParameterList(ctx.parameterList());
        }

        // 3. 解析返回值类型
        Type returnType = parseReturnType(ctx.returnType());

        // 4. 解析methodBlock
        Description description = null;
        Business business = null;
        List<CallReference> callReferenceList = null;
        if (ctx.methodBlock() != null) {
            var body = ctx.methodBlock().methodBody();
            if (body != null) {
                for (var prop : body.methodProperty()) {
                    // 4.1 解析description
                    if (prop.descriptionProperty() != null) {
                        if (description != null) {
                            throw new DslException(
                                    "Duplicate description in service '" + identifier + "'",
                                    prop.getStart().getLine(),
                                    prop.getStart().getCharPositionInLine());
                        }
                        description = new Description(prop.descriptionProperty().StringLiteral().getText());
                    }

                    // 4.2 解析business
                    if (prop.businessProperty() != null) {
                        if (business != null) {
                            throw new DslException(
                                    "Duplicate business in service '" + identifier + "'",
                                    prop.getStart().getLine(),
                                    prop.getStart().getCharPositionInLine());
                        }
                        business = new Business(prop.businessProperty().StringLiteral().getText());
                    }

                    // 4.3 解析callReferenceList
                    if (prop.callsProperty() != null) {
                        if (callReferenceList != null) {
                            throw new DslException(
                                    "Duplicate callReferenceList in service '" + identifier + "'",
                                    prop.getStart().getLine(),
                                    prop.getStart().getCharPositionInLine());
                        }
                        var list = prop.callsProperty();
                        if (list != null) {
                            callReferenceList = parseCallReferenceList(list.callReferenceList());
                        }
                    }
                }
            }
        }

        return new MethodDeclaration(identifier, parameterList, returnType, description, business, callReferenceList);
    }

    /**
     * 解析端点
     *
     * @param ctx the parse tree
     * @return 端点对象
     */
    private EndpointDeclaration parseEndpointDeclaration(FlowaidDSLParser.EndpointDeclarationContext ctx) {
        // 1. 获取httpMethod
        String httpMethod = ctx.HTTP_METHOD().getText();

        // 2. 获取path
        Path path = parsePath(ctx.path());

        // 3. 解析parameterList
        List<Parameter> parameterList = null;
        if (ctx.parameterList() != null) {
            parameterList = parseParameterList(ctx.parameterList());
        }

        // 4. 获取returnType
        Type returnType = parseReturnType(ctx.returnType());

        // 5. 解析endpointBlock
        Description description = null;
        Delegates delegates = null;
        if (ctx.endpointBlock() != null) {
            var body = ctx.endpointBlock().endpointBody();
            if (body != null) {
                for (var prop : body.endpointProperty()) {
                    // 5.1 解析description
                    if (prop.descriptionProperty() != null) {
                        if (description != null) {
                            throw new DslException(
                                    "Duplicate description in endpoint",
                                    prop.getStart().getLine(),
                                    prop.getStart().getCharPositionInLine());
                        }
                        description = new Description(prop.descriptionProperty().StringLiteral().getText());
                    }

                    // 5.2 解析delegates
                    if (prop.delegatesProperty() != null) {
                        if (delegates != null) {
                            throw new DslException(
                                    "Duplicate delegates in endpoint",
                                    prop.getStart().getLine(),
                                    prop.getStart().getCharPositionInLine());
                        }
                        var ref = prop.delegatesProperty().delegateReference();
                        delegates = new Delegates(
                                ref.Identifier(0).getText(),
                                ref.Identifier(1).getText()
                        );
                    }
                }
            }
        }

        return new EndpointDeclaration(httpMethod, path, parameterList, returnType, description, delegates);
    }

    /**
     * 解析参数列表
     *
     * @param ctx the parse tree
     * @return 参数列表
     */
    private List<Parameter> parseParameterList(FlowaidDSLParser.ParameterListContext ctx) {
        List<Parameter> parameterList = new ArrayList<>();
        for (var param : ctx.parameter()) {
            // 解析Parameter
            // 1. 解析parameterAnnotation
            String parameterAnnotation = null;
            if (param.parameterAnnotation() != null) {
                parameterAnnotation = param.parameterAnnotation().getText();
            }

            // 2. 获取identifier
            String identifier = param.Identifier().getText();

            // 3. 获取parameterType
            Type parameterType = parseParameterType(param.parameterType());

            // 4. 获取defaultValue
            Literal defaultValue = null;
            if (param.ASSIGN() != null) {
                defaultValue = new Literal(param.literal().getText());
            }

            parameterList.add(new Parameter(identifier, parameterAnnotation, parameterType, defaultValue));
        }
        return parameterList;
    }

    /**
     * 解析字段声明列表
     *
     * @param ctx the parse tree
     * @return 字段声明列表
     */
    private List<FieldDeclaration> parseFieldDeclarationList(FlowaidDSLParser.FieldDeclarationListContext ctx) {
        List<FieldDeclaration> fieldDeclarationList = new ArrayList<>();
        for (var field : ctx.fieldDeclaration()) {
            // 1. 获取identifier
            String identifier = field.Identifier().getText();

            // 2. 获取fieldType
            Type fieldType = parseFieldType(field.fieldType());

            // 3. 解析默认值
            Literal defaultValue = null;
            if (field.ASSIGN() != null) {
                defaultValue = new Literal(field.literal().getText());
            }

            fieldDeclarationList.add(new FieldDeclaration(identifier, fieldType, defaultValue));
        }
        return fieldDeclarationList;
    }

    /**
     * 解析calls数组
     *
     * @param ctx the parse tree
     * @return calls数组对象
     */
    private List<CallReference> parseCallReferenceList(FlowaidDSLParser.CallReferenceListContext ctx) {
        List<CallReference> callReferenceList = new ArrayList<>();
        for (var call : ctx.callReference()) {
            if (call.Identifier().size() == 2) {
                callReferenceList.add(new CallReference(
                        null,
                        call.Identifier(0).getText(),
                        call.Identifier(1).getText()
                ));
            } else {
                callReferenceList.add(new CallReference(
                        call.Identifier(0).getText(),
                        call.Identifier(1).getText(),
                        call.Identifier(2).getText()
                ));
            }
        }
        return callReferenceList;
    }

    /**
     * 解析路径
     *
     * @param ctx the parse tree
     * @return 路径对象
     */
    private Path parsePath(FlowaidDSLParser.PathContext ctx) {
        List<PathSegment> segments = new ArrayList<>();

        for (var child : ctx.children) {
            if (child instanceof TerminalNode tNode) {
                if (tNode.getText().equals("/"))
                    continue;
                segments.add(new PathSegment(tNode.getText(), false));
            } else if (child instanceof FlowaidDSLParser.PathSegmentContext segCtx) {
                String varName = segCtx.Identifier().getText();
                segments.add(new PathSegment(varName, true));
            }
        }

        return new Path(segments);
    }

    // ============================== 类型系统解析 ==============================

    private Type parseType(FlowaidDSLParser.TypeContext ctx) {
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.genericType() != null)
            return parseGenericType(ctx.genericType());
        throw new DslException(
                "Unknown type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析参数列表类型
     *
     * @param ctx the parse tree
     * @return 类型对象
     */
    private Type parseParameterType(FlowaidDSLParser.ParameterTypeContext ctx) {
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        throw new DslException(
                "Unknown type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析返回值类型
     *
     * @param ctx the parse tree
     * @return 类型对象
     */
    private Type parseReturnType(FlowaidDSLParser.ReturnTypeContext ctx) {
        if (ctx.VOID() != null)
            return new VoidType();
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        throw new DslException(
                "Unknown type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析字段定义类型
     *
     * @param ctx the parse tree
     * @return 类型对象
     */
    private Type parseFieldType(FlowaidDSLParser.FieldTypeContext ctx) {
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.genericType() != null)
            return parseGenericType(ctx.genericType());
        throw new DslException(
                "Unknown type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析原始类型
     *
     * @param ctx the parse tree
     * @return 原始类型对象
     */
    private PrimitiveType parsePrimitiveType(FlowaidDSLParser.PrimitiveTypeContext ctx) {
        if (ctx.TSTRING() != null)
            return new PrimitiveType(ctx.TSTRING().getText());
        if (ctx.TLONG() != null)
            return new PrimitiveType(ctx.TLONG().getText());
        if (ctx.TINTEGER() != null)
            return new PrimitiveType(ctx.TINTEGER().getText());
        if (ctx.TBOOLEAN() != null)
            return new PrimitiveType(ctx.TBOOLEAN().getText());
        if (ctx.TDOUBLE() != null)
            return new PrimitiveType(ctx.TDOUBLE().getText());
        if (ctx.TFLOAT() != null)
            return new PrimitiveType(ctx.TFLOAT().getText());
        if (ctx.TBIGDECIMAL() != null)
            return new PrimitiveType(ctx.TBIGDECIMAL().getText());
        if (ctx.TLOCALDATE() != null)
            return new PrimitiveType(ctx.TLOCALDATE().getText());
        if (ctx.TLOCALDATETIME() != null)
            return new PrimitiveType(ctx.TLOCALDATETIME().getText());
        if (ctx.TLOCALTIME() != null)
            return new PrimitiveType(ctx.TLOCALTIME().getText());
        if (ctx.TDATE() != null)
            return new PrimitiveType(ctx.TDATE().getText());
        if (ctx.TOBJECT() != null)
            return new PrimitiveType(ctx.TOBJECT().getText());
        throw new DslException(
                "Unknown primitive type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析实体类型
     * 三种情况：
     * 1. Identifier entityBody → 具名内联（identifier 非 null，entityBody 非 null）
     * 2. entityBody → 匿名内联（identifier 为 null，entityBody 非 null）
     * 3. Identifier → 简单引用（identifier 非 null，entityBody 为 null）
     *
     * @param ctx the parse tree
     * @return 实体类型对象
     */
    private EntityType parseEntityType(FlowaidDSLParser.EntityTypeContext ctx) {
        // 1. 解析identifier
        String identifier = null;
        if (ctx.Identifier() != null) {
            identifier = ctx.Identifier().getText();
        }

        // 2. 解析entityBody
        List<FieldDeclaration> fieldDeclarationList = null;
        if (ctx.entityBody() != null) {
            var list = ctx.entityBody().fieldDeclarationList();
            if (list != null) {
                fieldDeclarationList = parseFieldDeclarationList(list);
            }
        }

        return new EntityType(identifier, fieldDeclarationList);
    }

    /**
     * 解析枚举类型
     * 三种情况：
     * 1. Identifier enumBody → 具名内联（identifier 非 null，enumBody 非 null）
     * 2. enumBody → 匿名内联（identifier 为 null，enumBody 非 null）
     * 3. enumBody → 简单引用（identifier 非 null，enumBody 为 null）
     *
     * @param ctx the parse tree
     * @return 枚举类型对象
     */
    private EnumType parseEnumType(FlowaidDSLParser.EnumTypeContext ctx) {
        // 1. 解析identifier
        String identifier = null;
        if (ctx.Identifier() != null) {
            identifier = ctx.Identifier().getText();
        }

        // 2. 解析enumBody
        List<String> enumValueList = null;
        if (ctx.enumBody() != null) {
            var list = ctx.enumBody().enumValueList();
            if (list != null) {
                enumValueList = new ArrayList<>();
                for (var enumValue : list.Identifier()) {
                    enumValueList.add(enumValue.getText());
                }
            }
        }

        return new EnumType(identifier, enumValueList);
    }

    /**
     * 解析泛型类型
     *
     * @param ctx the parse tree
     * @return 泛型类型（直接使用顶层抽象Type）
     */
    private Type parseGenericType(FlowaidDSLParser.GenericTypeContext ctx) {
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        if (ctx.wildcard() != null)
            return parseWildcardType(ctx.wildcard());
        throw new DslException(
                "Unknown generic type",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }

    /**
     * 解析列表或集合类型
     *
     * @param ctx the parse tree
     * @return 列表或集合类型对象
     */
    private ListSetType parseListSetType(FlowaidDSLParser.ListSetGenericContext ctx) {
        // 1. 获取rawType
        String rawType = null;
        if (ctx.LIST() != null) {
            rawType = ctx.LIST().getText();
        } else {
            rawType = ctx.SET().getText();
        }

        // 2. 获取elementType
        Type elementType = parseTypeArgument(ctx.typeArgument());

        return new ListSetType(rawType, elementType);
    }

    /**
     * 解析映射对象
     *
     * @param ctx the parse tree
     * @return 映射类型对象
     */
    private MapType parseMapType(FlowaidDSLParser.MapGenericContext ctx) {
        // 1. 获取keyType
        Type keyType = parseTypeArgument(ctx.typeArgument(0));

        // 2. 获取valueType
        Type valueType = parseTypeArgument(ctx.typeArgument(1));

        return new MapType(keyType, valueType);
    }

    /**
     * 解析范围类型
     *
     * @param ctx the parse tree
     * @return 范围类型对象
     */
    private WildcardType parseWildcardType(FlowaidDSLParser.WildcardContext ctx) {
        // 1. 获取kind
        String kind = null;
        if (ctx.EXTENDS() != null) {
            kind = ctx.EXTENDS().getText();
        } else if (ctx.SUPER() != null) {
            kind = ctx.SUPER().getText();
        }

        if (kind == null)
            return new WildcardType(null, null); // 无边界类型"?"

        // 2. 获取boundType
        Type boundType = parseType(ctx.type());

        return new WildcardType(kind, boundType);
    }

    /**
     * 解析类型参数
     *
     * @param ctx the parse tree
     * @return 类型参数对象
     */
    private Type parseTypeArgument(FlowaidDSLParser.TypeArgumentContext ctx) {
        if (ctx.type() != null)
            return parseType(ctx.type());
        if (ctx.wildcard() != null)
            return parseWildcardType(ctx.wildcard());
        throw new DslException(
                "Unknown type argument",
                ctx.getStart().getLine(),
                ctx.getStart().getCharPositionInLine()
        );
    }
}
