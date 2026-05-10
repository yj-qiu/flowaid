package com.flowaid.core.dsl.discovering;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.antlr4.FlowaidDSLParser;
import com.flowaid.core.dsl.model.component.*;
import com.flowaid.core.dsl.model.core.Range;
import com.flowaid.core.dsl.model.core.Reference;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.dsl.model.enumeration.HttpMethod;
import com.flowaid.core.dsl.model.enumeration.ParameterAnnotation;
import com.flowaid.core.dsl.model.type.*;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Discovering Pass - 将 ANTLR4 的 AST 转换为 Node 树。
 *
 * <h2>职责</h2>
 * <ol>
 *   <li>遍历 ANTLR4 生成的 ParseTree（AST）</li>
 *   <li>创建对应的 Model 对象（Node 子类）</li>
 *   <li>使用 Reference 封装所有引用，而非 String</li>
 *   <li>收集位置信息（Range, filePath）</li>
 *   <li><b>不</b>进行即时 Linking（由后续 LinkingPass 负责）</li>
 * </ol>
 *
 * <h2>工作流程</h2>
 * <pre>
 *     DSL 源代码
 *          ↓
 *     ANTLR4 Lexer（词法分析）
 *          ↓
 *     ANTLR4 Parser（语法分析）
 *          ↓
 *     ParseTree (AST)
 *          ↓
 *     DiscoveringPass.visit()  ← 当前
 *          ↓
 *     Node 树（Model 对象）
 *          ↓
 *     IndexingPass
 *          ↓
 *     LinkingPass
 * </pre>
 *
 * <h2>引用类型对照表</h2>
 * <table>
 *   <tr><th>字段</th><th>路径形式</th><th>Reference 类型</th></tr>
 *   <tr><td>ModuleFile.services</td><td>单段</td><td>Reference&lt;ServiceFile&gt;</td></tr>
 *   <tr><td>ModuleFile.controllers</td><td>单段</td><td>Reference&lt;ControllerFile&gt;</td></tr>
 *   <tr><td>ModuleFile.entities</td><td>单段</td><td>Reference&lt;EntityFile&gt;</td></tr>
 *   <tr><td>ServiceFile.extends_</td><td>单段</td><td>Reference&lt;ServiceFile&gt;</td></tr>
 *   <tr><td>EntityFile.extends_</td><td>单段</td><td>Reference&lt;EntityFile&gt;</td></tr>
 *   <tr><td>Delegates</td><td>两段</td><td>Reference&lt;ServiceFile&gt;</td></tr>
 *   <tr><td>CallReference</td><td>2-3段</td><td>Reference&lt;ModuleFile&gt;, Reference&lt;ServiceFile&gt;</td></tr>
 *   <tr><td>EntityType.reference</td><td>单段</td><td>Reference&lt;EntityFile&gt;</td></tr>
 *   <tr><td>EnumType.reference</td><td>单段</td><td>Reference&lt;EnumFile&gt;</td></tr>
 * </table>
 *
 * <h2>设计原则</h2>
 * <ul>
 *   <li>非中断式：遇到错误记录到 Node.diagnostics()，不抛异常</li>
 *   <li>延迟 Linking：Reference.target 在后续 LinkingPass 时才被设置</li>
 *   <li>位置信息：每个节点都记录 Range 用于错误定位</li>
 * </ul>
 */
public class DiscoveringPass extends BaseDiscoveringPass<FlowaidFile> {

    public DiscoveringPass(FileMeta sourceFile) {
        super(sourceFile);
    }

    /**
     * 入口方法：根据文件类型分发到对应的 visit 方法。
     * <br>
     * G4 语法：flowaidFile : moduleFile | serviceFile | entityFile | ...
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
        throw new IllegalStateException("Unknown file type at " + ctx.getStart().getLine());
    }

    /**
     * 解析模块文件。
     * <br>
     * G4 语法：moduleFile : MODULE Identifier LBRACE moduleBody? RBRACE
     * <br>
     * moduleBody 包含：
     * <ul>
     *   <li>description: 描述</li>
     *   <li>services: [ Service1, Service2, ... ]</li>
     *   <li>controllers: [ Controller1, ... ]</li>
     *   <li>entities: [ Entity1, ... ]</li>
     *   <li>utils: [ Util1, ... ]</li>
     *   <li>components: [ Component1, ... ]</li>
     * </ul>
     */
    @Override
    public ModuleFile visitModuleFile(FlowaidDSLParser.ModuleFileContext ctx) {
        String identifier = ctx.Identifier().getText();
        Range range = createRange(ctx);

        Description description = null;
        List<Reference<ServiceFile>> services = new ArrayList<>();
        List<Reference<ControllerFile>> controllers = new ArrayList<>();
        List<Reference<FlowaidFile>> entities = new ArrayList<>();
        List<Reference<UtilFile>> utils = new ArrayList<>();
        List<Reference<ComponentFile>> components = new ArrayList<>();

        boolean hasDescription = false;
        boolean hasServices = false;
        boolean hasControllers = false;
        boolean hasEntities = false;
        boolean hasUtils = false;
        boolean hasComponents = false;

        if (ctx.moduleBody() != null) {
            for (var prop : ctx.moduleBody().moduleProperty()) {
                // description: "模块描述"
                if (prop.descriptionProperty() != null) {
                    if (!hasDescription) {
                        description = createDescription(prop.descriptionProperty());
                    }
                    checkDuplicate(hasDescription, "description", prop.descriptionProperty());
                    hasDescription = true;
                }

                // services: [ Service1, Service2 ]
                if (prop.SERVICES() != null && prop.identifierList() != null) {
                    if (!hasServices) {
                        for (var id : prop.identifierList().Identifier()) {
                            Reference<ServiceFile> ref = createSingleReference(id.getText(), id, ServiceFile.class);
                            services.add(ref);
                        }
                    }
                    checkDuplicate(hasServices, "services", prop);
                    hasServices = true;
                }

                // controllers: [ Controller1 ]
                if (prop.CONTROLLERS() != null && prop.identifierList() != null) {
                    if (!hasControllers) {
                        for (var id : prop.identifierList().Identifier()) {
                            Reference<ControllerFile> ref = createSingleReference(id.getText(), id, ControllerFile.class);
                            controllers.add(ref);
                        }
                    }
                    checkDuplicate(hasControllers, "controllers", prop);
                    hasControllers = true;
                }

                // entities: [ Entity1, Entity2 ]
                if (prop.ENTITIES() != null && prop.identifierList() != null) {
                    if (!hasEntities) {
                        for (var id : prop.identifierList().Identifier()) {
                            Reference<FlowaidFile> ref = createSingleReference(id.getText(), id, FlowaidFile.class);
                            entities.add(ref);
                        }
                    }
                    checkDuplicate(hasEntities, "entities", prop);
                    hasEntities = true;
                }

                // utils: [ Util1 ]
                if (prop.UTILS() != null && prop.identifierList() != null) {
                    if (!hasUtils) {
                        for (var id : prop.identifierList().Identifier()) {
                            Reference<UtilFile> ref = createSingleReference(id.getText(), id, UtilFile.class);
                            utils.add(ref);
                        }
                    }
                    checkDuplicate(hasUtils, "utils", prop);
                    hasUtils = true;
                }

                // components: [ Component1 ]
                if (prop.COMPONENTS() != null && prop.identifierList() != null) {
                    if (!hasComponents) {
                        for (var id : prop.identifierList().Identifier()) {
                            Reference<ComponentFile> ref = createSingleReference(id.getText(), id, ComponentFile.class);
                            components.add(ref);
                        }
                    }
                    checkDuplicate(hasComponents, "components", prop);
                    hasComponents = true;
                }
            }
        }

        return new ModuleFile(identifier, description, services, controllers, entities, utils, components, range, sourceFile);
    }

    /**
     * 解析服务文件。
     * </br>
     * G4 语法：serviceFile : SERVICE Identifier (EXTENDS Identifier)? LBRACE serviceBody RBRACE
     * </br>
     * serviceBody 包含：
     * <ul>
     *  <li>description: "服务描述"</li>
     *  <li>method 方法列表</li>
     * </ul>
     */
    @Override
    public ServiceFile visitServiceFile(FlowaidDSLParser.ServiceFileContext ctx) {
        String identifier = ctx.Identifier(0).getText();
        Range range = createRange(ctx);

        // extends BaseService
        Reference<ServiceFile> extends_ = null;
        if (ctx.EXTENDS() != null && ctx.Identifier().size() > 1) {
            String extendsText = ctx.Identifier(1).getText();
            extends_ = createSingleReference(extendsText, ctx.Identifier(1), ServiceFile.class);
        }

        Description description = null;
        List<MethodDeclaration> methods = new ArrayList<>();
        var body = ctx.serviceBody();
        if (body != null) {
            if (body.serviceProperty() != null) {
                description = createDescription(body.serviceProperty()
                        .servicePropertyContent()
                        .descriptionProperty()
                );
            }
            if (body.methodDeclaration() != null) {
                for (var method : body.methodDeclaration()) {
                    methods.add(parseMethodDeclaration(method));
                }
            }
        }

        return new ServiceFile(identifier, extends_, description, methods, range, sourceFile);
    }

    /**
     * 解析控制器文件。
     * <p>
     * G4 语法：controllerFile : CONTROLLER Identifier LBRACE controllerBody? RBRACE
     * <p>
     * controllerBody 包含：
     * <ul>
     *   <li>description: "描述"</li>
     *   <li>basePath: /api/v1</li>
     *   <li>endpoint 端点列表</li>
     * </ul>
     */
    @Override
    public ControllerFile visitControllerFile(FlowaidDSLParser.ControllerFileContext ctx) {
        String identifier = ctx.Identifier().getText();
        Range range = createRange(ctx);

        Description description = null;
        Path basePath = null;
        List<EndpointDeclaration> endpoints = new ArrayList<>();
        boolean hasDescription = false;
        boolean hasBasePath = false;
        var body = ctx.controllerBody();
        if (body != null) {
            for (var prop : body.controllerProperty()) {
                var content = prop.controllerPropertyContent();
                // description: "控制器描述"
                if (content.descriptionProperty() != null) {
                    if (!hasDescription) {
                        description = createDescription(content.descriptionProperty());
                    }
                    checkDuplicate(hasDescription, "controller description", content.descriptionProperty());
                    hasDescription = true;
                }
                // basePath: /api/v1
                if (content.basePathProperty() != null) {
                    if (!hasBasePath) {
                        basePath = parsePath(content.basePathProperty().path());
                    }
                    checkDuplicate(hasBasePath, "controller basePath", content.basePathProperty());
                    hasBasePath = true;
                }
            }
            // endpoint GET /users/:id : User
            if (body.endpointDeclaration() != null) {
                for (var endpoint : body.endpointDeclaration()) {
                    endpoints.add(parseEndpointDeclaration(endpoint));
                }
            }
        }

        return new ControllerFile(identifier, description, basePath, endpoints, range, sourceFile);
    }

    /**
     * 解析实体文件。
     * <p>
     * G4 语法：entityFile : ENTITY Identifier (EXTENDS Identifier)? entityBody
     * <p>
     * entityBody : LBRACE fieldDeclarationList? RBRACE
     */
    @Override
    public EntityFile visitEntityFile(FlowaidDSLParser.EntityFileContext ctx) {
        String identifier = ctx.Identifier(0).getText();
        Range range = createRange(ctx);

        // extends BaseEntity
        Reference<EntityFile> extends_ = null;
        if (ctx.EXTENDS() != null && ctx.Identifier().size() > 1) {
            String extendsText = ctx.Identifier(1).getText();
            extends_ = createSingleReference(extendsText, ctx.Identifier(1), EntityFile.class);
        }

        List<FieldDeclaration> entityBody = new ArrayList<>();
        var body = ctx.entityBody();
        if (body.fieldDeclarationList() != null) {
            entityBody = parseFieldDeclarationList(body.fieldDeclarationList());
        }

        return new EntityFile(identifier, extends_, entityBody, range, sourceFile);
    }

    /**
     * 解析枚举文件。
     * <p>
     * G4 语法：enum_ : ENUM Identifier enumBody
     * enumBody : LBRACKET enumValueList? RBRACKET
     */
    @Override
    public EnumFile visitEnumFile(FlowaidDSLParser.EnumFileContext ctx) {
        String identifier = ctx.Identifier().getText();
        Range range = createRange(ctx);

        List<String> enumBody = new ArrayList<>();
        var body = ctx.enumBody();
        if (body.enumValueList() != null) {
            for (var enumValue : body.enumValueList().Identifier()) {
                enumBody.add(enumValue.getText());
            }
        }

        return new EnumFile(identifier, enumBody, range, sourceFile);
    }

    /**
     * 解析工具文件。
     * <p>
     * G4 语法：utilFile : UTIL Identifier (EXTENDS Identifier)? LBRACE utilBody RBRACE
     */
    @Override
    public UtilFile visitUtilFile(FlowaidDSLParser.UtilFileContext ctx) {
        String identifier = ctx.Identifier(0).getText();
        Range range = createRange(ctx);

        // extends BaseUtil
        Reference<UtilFile> extends_ = null;
        if (ctx.EXTENDS() != null && ctx.Identifier().size() > 1) {
            String extendsText = ctx.Identifier(1).getText();
            extends_ = createSingleReference(extendsText, ctx.Identifier(1), UtilFile.class);
        }

        Description description = null;
        List<MethodDeclaration> methods = new ArrayList<>();
        var body = ctx.utilBody();
        if (body != null) {
            if (body.utilProperty() != null) {
                description = createDescription(body.utilProperty().utilPropertyContent().descriptionProperty());
            }
            if (body.methodDeclaration() != null) {
                for (var method : body.methodDeclaration()) {
                    methods.add(parseMethodDeclaration(method));
                }
            }
        }

        return new UtilFile(identifier, extends_, description, methods, range, sourceFile);
    }

    /**
     * 解析组件文件。
     * <p>
     * G4 语法：componentFile : COMPONENT Identifier (EXTENDS Identifier)? LBRACE componentBody RBRACE
     */
    @Override
    public ComponentFile visitComponentFile(FlowaidDSLParser.ComponentFileContext ctx) {
        String identifier = ctx.Identifier(0).getText();
        Range range = createRange(ctx);

        // extends BaseComponent
        Reference<ComponentFile> extends_ = null;
        if (ctx.EXTENDS() != null && ctx.Identifier().size() > 1) {
            String extendsText = ctx.Identifier(1).getText();
            extends_ = createSingleReference(extendsText, ctx.Identifier(1), ComponentFile.class);
        }

        Description description = null;
        List<MethodDeclaration> methods = new ArrayList<>();
        var body = ctx.componentBody();
        if (body != null) {
            if (body.componentProperty() != null) {
                description = createDescription(body.componentProperty().componentPropertyContent().descriptionProperty());
            }
            if (body.methodDeclaration() != null) {
                for (var method : body.methodDeclaration()) {
                    methods.add(parseMethodDeclaration(method));
                }
            }
        }

        return new ComponentFile(identifier, extends_, description, methods, range, sourceFile);
    }

    // ============================== 方法相关解析 ==============================

    /**
     * 解析方法声明。
     * <p>
     * G4 语法：</br>
     * methodDeclaration : METHOD Identifier LPAREN parameterList? RPAREN COLON returnType (methodBlock | SEMICOLON) </br>
     * methodBlock : LBRACE methodBody? RBRACE </br>
     * methodBody : methodProperty (SEMICOLON methodProperty)* SEMICOLON? </br>
     * methodProperty : descriptionProperty | businessProperty | callsProperty
     * <p>
     */
    private MethodDeclaration parseMethodDeclaration(FlowaidDSLParser.MethodDeclarationContext ctx) {
        String identifier = ctx.Identifier().getText();
        Range range = createRange(ctx);

        // 解析参数列表
        List<Parameter> parameterList = new ArrayList<>();
        if (ctx.parameterList() != null) {
            parameterList = parseParameterList(ctx.parameterList());
        }

        // 解析返回类型
        Type returnType = parseReturnType(ctx.returnType());

        // 解析方法体内容（可选）
        Description description = null;
        Business business = null;
        List<CallReference> callReferenceList = new ArrayList<>();
        boolean hasDescription = false;
        boolean hasBusiness = false;
        boolean hasCalls = false;
        if (ctx.methodBlock() != null) {
            var methodBody = ctx.methodBlock().methodBody();
            if (methodBody != null) {
                for (var prop : methodBody.methodProperty()) {
                    // description: "方法描述"
                    if (prop.descriptionProperty() != null) {
                        if (!hasDescription) {
                            description = createDescription(prop.descriptionProperty());
                        }
                        checkDuplicate(hasDescription, "method description", prop.descriptionProperty());
                        hasDescription = true;
                    }
                    // business: "自然语言描述的业务逻辑"
                    if (prop.businessProperty() != null) {
                        if (!hasBusiness) {
                            String text = prop.businessProperty().StringLiteral().getText();
                            business = new Business(text, createRange(prop.businessProperty()), sourceFile);
                        }
                        checkDuplicate(hasBusiness, "method business", prop.businessProperty());
                        hasBusiness = true;
                    }
                    // calls: [ Service1.method1, Service2.method2 ]
                    if (prop.callsProperty() != null) {
                        if (!hasCalls) {
                            var calls = prop.callsProperty().callReferenceList();
                            if (calls != null) {
                                callReferenceList = parseCallReferenceList(calls);
                            }
                        }
                        checkDuplicate(hasCalls, "method calls", prop.callsProperty());
                        hasCalls = true;
                    }
                }
            }
        }

        return new MethodDeclaration(identifier, parameterList, returnType, description, business, callReferenceList, range, sourceFile);
    }

    /**
     * 解析端点声明。
     * <p>
     * G4 语法：endpointDeclaration : ENDPOINT HTTP_METHOD path LPAREN parameterList? RPAREN COLON returnType (endpointBlock | SEMICOLON)
     */
    private EndpointDeclaration parseEndpointDeclaration(FlowaidDSLParser.EndpointDeclarationContext ctx) {
        HttpMethod httpMethod = HttpMethod.fromString(ctx.HTTP_METHOD().getText());
        Range range = createRange(ctx);

        // 解析 HTTP 路径，如 /users/:id
        Path path = null;
        if (ctx.path() != null) {
            path = parsePath(ctx.path());
        }

        // 解析参数列表
        List<Parameter> parameterList = new ArrayList<>();
        if (ctx.parameterList() != null) {
            parameterList = parseParameterList(ctx.parameterList());
        }

        // 解析返回类型
        Type returnType = parseReturnType(ctx.returnType());

        // 解析端点体内容（可选）
        Description description = null;
        Delegates delegates = null;
        boolean hasDescription = false;
        boolean hasDelegates = false;
        if (ctx.endpointBlock() != null) {
            var body = ctx.endpointBlock().endpointBody();
            if (body != null) {
                for (var prop : body.endpointProperty()) {
                    if (prop.descriptionProperty() != null) {
                        if (!hasDescription) {
                            description = createDescription(prop.descriptionProperty());
                        }
                        checkDuplicate(hasDescription, "endpoint description", prop.descriptionProperty());
                        hasDescription = true;
                    }
                    // delegates: UserService.getUser
                    if (prop.delegatesProperty() != null) {
                        if (!hasDelegates) {
                            delegates = parseDelegates(prop.delegatesProperty().delegateReference());
                        }
                        checkDuplicate(hasDelegates, "endpoint delegates", prop.delegatesProperty());
                        hasDelegates = true;
                    }
                }
            }
        }

        return new EndpointDeclaration(httpMethod, path, parameterList, returnType, description, delegates, range, sourceFile);
    }

    /**
     * 解析参数列表。
     * <p>
     * G4 语法：parameterList : parameter (COMMA parameter)* COMMA?
     * parameter : parameterAnnotation? Identifier COLON parameterType (ASSIGN literal)?
     */
    private List<Parameter> parseParameterList(FlowaidDSLParser.ParameterListContext ctx) {
        List<Parameter> parameterList = new ArrayList<>();
        for (var param : ctx.parameter()) {
            // 参数注解，如 @PathVariable, @RequestBody 等
            ParameterAnnotation parameterAnnotation = null;
            if (param.parameterAnnotation() != null) {
                parameterAnnotation = ParameterAnnotation.fromString(param.parameterAnnotation().getText());
            }

            String identifier = param.Identifier().getText();
            Type parameterType = parseParameterType(param.parameterType());

            // 参数默认值，如 name: String = "default"
            Literal defaultValue = null;
            if (param.ASSIGN() != null && param.literal() != null) {
                String text = null;
                Reference<EnumFile> enumFileRef = null;
                if (param.literal().enumReference() != null) {
                    FlowaidDSLParser.EnumReferenceContext enumRef = param.literal().enumReference();
                    text = enumRef.Identifier(1).getText();
                    enumFileRef = createSingleReference(
                            enumRef.Identifier(0).getText(),
                            enumRef.Identifier(0),
                            EnumFile.class
                    );
                } else {
                    text = param.literal().getText();
                }
                defaultValue = new Literal(enumFileRef, text, createRange(param.literal()), sourceFile);
            }

            Parameter p = new Parameter(parameterAnnotation, identifier, parameterType, defaultValue, createRange(param), sourceFile);
            parameterList.add(p);
        }
        return parameterList;
    }

    /**
     * 解析字段声明列表。
     * <p>
     * G4 语法：fieldDeclarationList : (fieldDeclaration SEMICOLON)+
     * fieldDeclaration : Identifier COLON fieldType (ASSIGN literal)?
     */
    private List<FieldDeclaration> parseFieldDeclarationList(FlowaidDSLParser.FieldDeclarationListContext ctx) {
        List<FieldDeclaration> fieldDeclarationList = new ArrayList<>();
        for (var field : ctx.fieldDeclaration()) {
            String identifier = field.Identifier().getText();
            Type fieldType = parseFieldType(field.fieldType());

            // 字段默认值
            Literal defaultValue = null;
            if (field.ASSIGN() != null && field.literal() != null) {
                String text = null;
                Reference<EnumFile> enumFileRef = null;
                if (field.literal().enumReference() != null) {
                    FlowaidDSLParser.EnumReferenceContext enumRef = field.literal().enumReference();
                    text = enumRef.Identifier(1).getText();
                    enumFileRef = createSingleReference(
                            enumRef.Identifier(0).getText(),
                            enumRef.Identifier(0),
                            EnumFile.class
                    );
                } else {
                    text = field.literal().getText();
                }
                defaultValue = new Literal(enumFileRef, text, createRange(field.literal()), sourceFile);
            }

            FieldDeclaration fd = new FieldDeclaration(identifier, fieldType, defaultValue, createRange(field), sourceFile);
            fieldDeclarationList.add(fd);
        }
        return fieldDeclarationList;
    }

    // ============================== 引用解析 ==============================

    /**
     * 解析方法调用引用列表。
     * <p>
     * G4 语法：callsProperty : CALLS COLON LBRACKET callReferenceList? RBRACKET
     */
    private List<CallReference> parseCallReferenceList(FlowaidDSLParser.CallReferenceListContext ctx) {
        List<CallReference> callReferenceList = new ArrayList<>();
        for (var call : ctx.callReference()) {
            CallReference cr = parseCallReference(call);
            callReferenceList.add(cr);
        }
        return callReferenceList;
    }

    /**
     * 解析单个方法调用引用。
     * <p>
     * 支持两种形式：
     * <ul>
     *   <li>两段式：file.method（如 UserService.getUser）</li>
     *   <li>三段式：module.file.method（如 order.UserService.getUser）</li>
     * </ul>
     * <p>
     * G4 语法：callReference : Identifier DOT Identifier (DOT Identifier)?
     */
    private CallReference parseCallReference(FlowaidDSLParser.CallReferenceContext ctx) {
        Range range = createRange(ctx);
        List<TerminalNode> identifiers = ctx.Identifier();

        if (identifiers.size() == 2) {
            // 两段式：file.method
            String fileText = identifiers.get(0).getText();
            String methodText = identifiers.get(1).getText();
            Reference<FlowaidFile> fileRef = createSingleReference(fileText, identifiers.get(0), FlowaidFile.class);
            Reference<MethodDeclaration> methodRef = createSingleReference(methodText, identifiers.get(1), MethodDeclaration.class);
            return new CallReference(null, fileRef, methodRef, range, sourceFile);
        } else if (identifiers.size() == 3) {
            // 三段式：module.file.method
            String moduleText = identifiers.get(0).getText();
            String fileText = identifiers.get(1).getText();
            String methodText = identifiers.get(2).getText();
            Reference<ModuleFile> moduleRef = createSingleReference(moduleText, identifiers.get(0), ModuleFile.class);
            Reference<FlowaidFile> fileRef = createSingleReference(fileText, identifiers.get(1), FlowaidFile.class);
            Reference<MethodDeclaration> methodRef = createSingleReference(methodText, identifiers.get(2), MethodDeclaration.class);
            return new CallReference(moduleRef, fileRef, methodRef, range, sourceFile);
        }

        throw new IllegalStateException("Invalid call reference at " + ctx.getStart().getLine());
    }

    /**
     * 解析委托引用。
     * <p>
     * G4 语法：delegateReference : Identifier DOT Identifier
     * 形式：service.method（如 UserService.getUser）
     */
    private Delegates parseDelegates(FlowaidDSLParser.DelegateReferenceContext ctx) {
        Range range = createRange(ctx);
        String serviceText = ctx.Identifier(0).getText();
        String methodText = ctx.Identifier(1).getText();
        Reference<ServiceFile> serviceRef = createSingleReference(serviceText, ctx.Identifier(0), ServiceFile.class);
        Reference<MethodDeclaration> methodRef = createSingleReference(methodText, ctx.Identifier(1), MethodDeclaration.class);
        return new Delegates(serviceRef, methodRef, range, sourceFile);
    }

    /**
     * 解析 HTTP 路径。
     * <p>
     * G4 语法：path : SLASH (Identifier | pathSegment) (SLASH (Identifier | pathSegment))*
     * pathSegment : LBRACE Identifier RBRACE
     * <p>
     * 示例：/users/:id/orders/:orderId
     * <ul>
     *   <li>"users" → 普通路径段</li>
     *   <li>":id" → 路径变量段（isVariable = true）</li>
     * </ul>
     */
    private Path parsePath(FlowaidDSLParser.PathContext ctx) {
        List<PathSegment> segments = new ArrayList<>();
        for (var child : ctx.children) {
            if (child instanceof TerminalNode tNode) {
                // 跳过 "/" 分隔符
                if (tNode.getText().equals("/"))
                    continue;
                // 普通路径段
                segments.add(new PathSegment(tNode.getText(), false, createRange(tNode), sourceFile));
            } else if (child instanceof FlowaidDSLParser.PathSegmentContext segCtx) {
                // 路径变量段，如 :id
                String varName = segCtx.Identifier().getText();
                segments.add(new PathSegment(varName, true, createRange(segCtx), sourceFile));
            }
        }
        return new Path(segments, createRange(ctx), sourceFile);
    }

    // ============================== 辅助方法 ==============================

    private Description createDescription(FlowaidDSLParser.DescriptionPropertyContext ctx) {
        String text = ctx.StringLiteral().getText();
        return new Description(text, createRange(ctx), sourceFile);
    }

    // ============================== 类型系统解析 ==============================

    /**
     * 解析通用类型（用于字段类型）。
     * <p>
     * G4 语法：type : primitiveType | entityType | enumType | genericType
     */
    private Type parseType(FlowaidDSLParser.TypeContext ctx) {
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.genericType() != null)
            return parseGenericType(ctx.genericType());
        if (ctx.definedType() != null)
            return parseDefinedType(ctx.definedType());
        throw new IllegalStateException("Unknown type at " + ctx.getStart().getLine());
    }

    /**
     * 解析参数类型。
     * <p>
     * G4 语法：parameterType : primitiveType | entityType | enumType | definedType | listSetGeneric | mapGeneric
     */
    private Type parseParameterType(FlowaidDSLParser.ParameterTypeContext ctx) {
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.definedType() != null)
            return parseDefinedType(ctx.definedType());
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        throw new IllegalStateException("Unknown parameter type at " + ctx.getStart().getLine());
    }

    /**
     * 解析返回类型。
     * <p>
     * G4 语法：returnType : primitiveType | entityType | enumType | definedType | listSetGeneric | mapGeneric | VOID
     */
    private Type parseReturnType(FlowaidDSLParser.ReturnTypeContext ctx) {
        if (ctx.VOID() != null)
            return new VoidType(createRange(ctx), sourceFile);
        if (ctx.primitiveType() != null)
            return parsePrimitiveType(ctx.primitiveType());
        if (ctx.entityType() != null)
            return parseEntityType(ctx.entityType());
        if (ctx.enumType() != null)
            return parseEnumType(ctx.enumType());
        if (ctx.definedType() != null)
            return parseDefinedType(ctx.definedType());
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        throw new IllegalStateException("Unknown return type at " + ctx.getStart().getLine());
    }

    /**
     * 解析字段类型。
     * <p>
     * G4 语法：fieldType : primitiveType | entityType | enumType | genericType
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
        if (ctx.definedType() != null)
            return parseDefinedType(ctx.definedType());
        throw new IllegalStateException("Unknown field type at " + ctx.getStart().getLine());
    }

    /**
     * 解析基础类型。
     * <p>
     * G4 语法：primitiveType : TSTRING | TLONG | TINTEGER | ...
     */
    private PrimitiveType parsePrimitiveType(FlowaidDSLParser.PrimitiveTypeContext ctx) {
        String typeName = ctx.getText();
        return new PrimitiveType(typeName, createRange(ctx), sourceFile);
    }

    /**
     * 解析实体类型。
     * <p>
     * G4 语法：entityType : Identifier entityBody | entityBody
     * <p>
     * 两种形式：
     * <ol>
     *   <li>具名内联：UserEntity { name: String }</li>
     *   <li>匿名内联：{ name: String, age: Integer }</li>
     * </ol>
     */
    private Type parseEntityType(FlowaidDSLParser.EntityTypeContext ctx) {
        String identifier = null;
        if (ctx.Identifier() != null) {
            identifier = ctx.Identifier().getText();
        }

        List<FieldDeclaration> fieldDeclarationList = new ArrayList<>();
        if (ctx.entityBody() != null) {
            var list = ctx.entityBody().fieldDeclarationList();
            if (list != null) {
                fieldDeclarationList = parseFieldDeclarationList(list);
            }
        }

        // 具名内联：UserEntity { name: String }
        if (identifier != null && !fieldDeclarationList.isEmpty()) {
            return new EntityType(identifier, fieldDeclarationList, createRange(ctx), sourceFile);
        }
        // 匿名内联：{ name: String }
        else if (!fieldDeclarationList.isEmpty()) {
            return new EntityType(fieldDeclarationList, createRange(ctx), sourceFile);
        }

        throw new IllegalStateException("Invalid entity type at " + ctx.getStart().getLine());
    }

    /**
     * 解析枚举类型。
     * <p>
     * G4 语法：enumType : Identifier enumBody | enumBody
     * <p>
     * 两种形式：
     * <ol>
     *   <li>具名内联：Status [ ACTIVE, INACTIVE ]</li>
     *   <li>匿名内联：[ ACTIVE, INACTIVE ]</li>
     * </ol>
     */
    private Type parseEnumType(FlowaidDSLParser.EnumTypeContext ctx) {
        String identifier = null;
        if (ctx.Identifier() != null) {
            identifier = ctx.Identifier().getText();
        }

        List<String> enumValueList = new ArrayList<>();
        if (ctx.enumBody() != null) {
            var list = ctx.enumBody().enumValueList();
            if (list != null) {
                for (var enumValue : list.Identifier()) {
                    enumValueList.add(enumValue.getText());
                }
            }
        }

        // 具名内联：Status [ ACTIVE, INACTIVE ]
        if (identifier != null && !enumValueList.isEmpty()) {
            return new EnumType(identifier, enumValueList, createRange(ctx), sourceFile);
        }
        // 匿名内联：[ ACTIVE, INACTIVE ]
        else if (!enumValueList.isEmpty()) {
            return new EnumType(enumValueList, createRange(ctx), sourceFile);
        }

        throw new IllegalStateException("Invalid enum type at " + ctx.getStart().getLine());
    }

    /**
     * 解析定义的类型引用。
     * <p>
     * G4 语法：definedType : Identifier
     * <p>
     * 用于引用已定义的 Entity 或 Enum 类型。
     */
    private Type parseDefinedType(FlowaidDSLParser.DefinedTypeContext ctx) {
        String identifier = ctx.Identifier().getText();
        return new DefinedType(identifier, createRange(ctx), sourceFile);
    }

    /**
     * 解析泛型类型。
     * <p>
     * G4 语法：genericType : listSetGeneric | mapGeneric | wildcard
     */
    private Type parseGenericType(FlowaidDSLParser.GenericTypeContext ctx) {
        if (ctx.listSetGeneric() != null)
            return parseListSetType(ctx.listSetGeneric());
        if (ctx.mapGeneric() != null)
            return parseMapType(ctx.mapGeneric());
        if (ctx.wildcard() != null)
            return parseWildcardType(ctx.wildcard());
        throw new IllegalStateException("Unknown generic type at " + ctx.getStart().getLine());
    }

    /**
     * 解析 List 或 Set 类型。
     * <p>
     * G4 语法：listSetGeneric : (LIST | SET) LT typeArgument GT
     * 示例：List&lt;User&gt;, Set&lt;Integer&gt;
     */
    private ListSetType parseListSetType(FlowaidDSLParser.ListSetGenericContext ctx) {
        String rawType = ctx.LIST() != null ? ctx.LIST().getText() : ctx.SET().getText();
        Type elementType = parseTypeArgument(ctx.typeArgument());
        return new ListSetType(rawType, elementType, createRange(ctx), sourceFile);
    }

    /**
     * 解析 Map 类型。
     * <p>
     * G4 语法：mapGeneric : MAP LT typeArgument COMMA typeArgument GT
     * 示例：Map&lt;String, User&gt;
     */
    private MapType parseMapType(FlowaidDSLParser.MapGenericContext ctx) {
        Type keyType = parseTypeArgument(ctx.typeArgument(0));
        Type valueType = parseTypeArgument(ctx.typeArgument(1));
        return new MapType(keyType, valueType, createRange(ctx), sourceFile);
    }

    /**
     * 解析通配符类型。
     * <p>
     * G4 语法：wildcard : QUESTION (EXTENDS | SUPER)? type
     * 示例：? extends Number, ? super Integer
     */
    private WildcardType parseWildcardType(FlowaidDSLParser.WildcardContext ctx) {
        String kind = null;
        if (ctx.EXTENDS() != null) {
            kind = ctx.EXTENDS().getText();
        } else if (ctx.SUPER() != null) {
            kind = ctx.SUPER().getText();
        }

        Type boundType = null;
        if (ctx.type() != null) {
            boundType = parseType(ctx.type());
        }

        return new WildcardType(kind, boundType, createRange(ctx), sourceFile);
    }

    /**
     * 解析类型参数。
     * <p>
     * G4 语法：typeArgument : type | wildcard
     */
    private Type parseTypeArgument(FlowaidDSLParser.TypeArgumentContext ctx) {
        if (ctx.type() != null)
            return parseType(ctx.type());
        if (ctx.wildcard() != null)
            return parseWildcardType(ctx.wildcard());
        throw new IllegalStateException("Unknown type argument at " + ctx.getStart().getLine());
    }
}
