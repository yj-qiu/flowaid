package com.flowaid.core.dsl.antlr4;// Generated from E:/Code/flowaid/flowaid-core/dsl/src/main/antlr4/FlowaidDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FlowaidDSLParser}.
 */
public interface FlowaidDSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#flowaidFile}.
	 * @param ctx the parse tree
	 */
	void enterFlowaidFile(FlowaidDSLParser.FlowaidFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#flowaidFile}.
	 * @param ctx the parse tree
	 */
	void exitFlowaidFile(FlowaidDSLParser.FlowaidFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#moduleFile}.
	 * @param ctx the parse tree
	 */
	void enterModuleFile(FlowaidDSLParser.ModuleFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#moduleFile}.
	 * @param ctx the parse tree
	 */
	void exitModuleFile(FlowaidDSLParser.ModuleFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#moduleBody}.
	 * @param ctx the parse tree
	 */
	void enterModuleBody(FlowaidDSLParser.ModuleBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#moduleBody}.
	 * @param ctx the parse tree
	 */
	void exitModuleBody(FlowaidDSLParser.ModuleBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#moduleProperty}.
	 * @param ctx the parse tree
	 */
	void enterModuleProperty(FlowaidDSLParser.ModulePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#moduleProperty}.
	 * @param ctx the parse tree
	 */
	void exitModuleProperty(FlowaidDSLParser.ModulePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierList(FlowaidDSLParser.IdentifierListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#identifierList}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierList(FlowaidDSLParser.IdentifierListContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#serviceFile}.
	 * @param ctx the parse tree
	 */
	void enterServiceFile(FlowaidDSLParser.ServiceFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#serviceFile}.
	 * @param ctx the parse tree
	 */
	void exitServiceFile(FlowaidDSLParser.ServiceFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void enterServiceBody(FlowaidDSLParser.ServiceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 */
	void exitServiceBody(FlowaidDSLParser.ServiceBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#serviceProperty}.
	 * @param ctx the parse tree
	 */
	void enterServiceProperty(FlowaidDSLParser.ServicePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#serviceProperty}.
	 * @param ctx the parse tree
	 */
	void exitServiceProperty(FlowaidDSLParser.ServicePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#servicePropertyContent}.
	 * @param ctx the parse tree
	 */
	void enterServicePropertyContent(FlowaidDSLParser.ServicePropertyContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#servicePropertyContent}.
	 * @param ctx the parse tree
	 */
	void exitServicePropertyContent(FlowaidDSLParser.ServicePropertyContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#controllerFile}.
	 * @param ctx the parse tree
	 */
	void enterControllerFile(FlowaidDSLParser.ControllerFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#controllerFile}.
	 * @param ctx the parse tree
	 */
	void exitControllerFile(FlowaidDSLParser.ControllerFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#controllerBody}.
	 * @param ctx the parse tree
	 */
	void enterControllerBody(FlowaidDSLParser.ControllerBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#controllerBody}.
	 * @param ctx the parse tree
	 */
	void exitControllerBody(FlowaidDSLParser.ControllerBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#controllerProperty}.
	 * @param ctx the parse tree
	 */
	void enterControllerProperty(FlowaidDSLParser.ControllerPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#controllerProperty}.
	 * @param ctx the parse tree
	 */
	void exitControllerProperty(FlowaidDSLParser.ControllerPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#controllerPropertyContent}.
	 * @param ctx the parse tree
	 */
	void enterControllerPropertyContent(FlowaidDSLParser.ControllerPropertyContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#controllerPropertyContent}.
	 * @param ctx the parse tree
	 */
	void exitControllerPropertyContent(FlowaidDSLParser.ControllerPropertyContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#basePathProperty}.
	 * @param ctx the parse tree
	 */
	void enterBasePathProperty(FlowaidDSLParser.BasePathPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#basePathProperty}.
	 * @param ctx the parse tree
	 */
	void exitBasePathProperty(FlowaidDSLParser.BasePathPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#endpointDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterEndpointDeclaration(FlowaidDSLParser.EndpointDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#endpointDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitEndpointDeclaration(FlowaidDSLParser.EndpointDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#endpointBlock}.
	 * @param ctx the parse tree
	 */
	void enterEndpointBlock(FlowaidDSLParser.EndpointBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#endpointBlock}.
	 * @param ctx the parse tree
	 */
	void exitEndpointBlock(FlowaidDSLParser.EndpointBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#endpointBody}.
	 * @param ctx the parse tree
	 */
	void enterEndpointBody(FlowaidDSLParser.EndpointBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#endpointBody}.
	 * @param ctx the parse tree
	 */
	void exitEndpointBody(FlowaidDSLParser.EndpointBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#endpointProperty}.
	 * @param ctx the parse tree
	 */
	void enterEndpointProperty(FlowaidDSLParser.EndpointPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#endpointProperty}.
	 * @param ctx the parse tree
	 */
	void exitEndpointProperty(FlowaidDSLParser.EndpointPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#delegatesProperty}.
	 * @param ctx the parse tree
	 */
	void enterDelegatesProperty(FlowaidDSLParser.DelegatesPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#delegatesProperty}.
	 * @param ctx the parse tree
	 */
	void exitDelegatesProperty(FlowaidDSLParser.DelegatesPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#delegateReference}.
	 * @param ctx the parse tree
	 */
	void enterDelegateReference(FlowaidDSLParser.DelegateReferenceContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#delegateReference}.
	 * @param ctx the parse tree
	 */
	void exitDelegateReference(FlowaidDSLParser.DelegateReferenceContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#entityFile}.
	 * @param ctx the parse tree
	 */
	void enterEntityFile(FlowaidDSLParser.EntityFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#entityFile}.
	 * @param ctx the parse tree
	 */
	void exitEntityFile(FlowaidDSLParser.EntityFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#enumFile}.
	 * @param ctx the parse tree
	 */
	void enterEnumFile(FlowaidDSLParser.EnumFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#enumFile}.
	 * @param ctx the parse tree
	 */
	void exitEnumFile(FlowaidDSLParser.EnumFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#utilFile}.
	 * @param ctx the parse tree
	 */
	void enterUtilFile(FlowaidDSLParser.UtilFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#utilFile}.
	 * @param ctx the parse tree
	 */
	void exitUtilFile(FlowaidDSLParser.UtilFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#utilBody}.
	 * @param ctx the parse tree
	 */
	void enterUtilBody(FlowaidDSLParser.UtilBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#utilBody}.
	 * @param ctx the parse tree
	 */
	void exitUtilBody(FlowaidDSLParser.UtilBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#utilProperty}.
	 * @param ctx the parse tree
	 */
	void enterUtilProperty(FlowaidDSLParser.UtilPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#utilProperty}.
	 * @param ctx the parse tree
	 */
	void exitUtilProperty(FlowaidDSLParser.UtilPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#utilPropertyContent}.
	 * @param ctx the parse tree
	 */
	void enterUtilPropertyContent(FlowaidDSLParser.UtilPropertyContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#utilPropertyContent}.
	 * @param ctx the parse tree
	 */
	void exitUtilPropertyContent(FlowaidDSLParser.UtilPropertyContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#componentFile}.
	 * @param ctx the parse tree
	 */
	void enterComponentFile(FlowaidDSLParser.ComponentFileContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#componentFile}.
	 * @param ctx the parse tree
	 */
	void exitComponentFile(FlowaidDSLParser.ComponentFileContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterComponentBody(FlowaidDSLParser.ComponentBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitComponentBody(FlowaidDSLParser.ComponentBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterComponentProperty(FlowaidDSLParser.ComponentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitComponentProperty(FlowaidDSLParser.ComponentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#componentPropertyContent}.
	 * @param ctx the parse tree
	 */
	void enterComponentPropertyContent(FlowaidDSLParser.ComponentPropertyContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#componentPropertyContent}.
	 * @param ctx the parse tree
	 */
	void exitComponentPropertyContent(FlowaidDSLParser.ComponentPropertyContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(FlowaidDSLParser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(FlowaidDSLParser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#methodBlock}.
	 * @param ctx the parse tree
	 */
	void enterMethodBlock(FlowaidDSLParser.MethodBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#methodBlock}.
	 * @param ctx the parse tree
	 */
	void exitMethodBlock(FlowaidDSLParser.MethodBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void enterMethodBody(FlowaidDSLParser.MethodBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#methodBody}.
	 * @param ctx the parse tree
	 */
	void exitMethodBody(FlowaidDSLParser.MethodBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#methodProperty}.
	 * @param ctx the parse tree
	 */
	void enterMethodProperty(FlowaidDSLParser.MethodPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#methodProperty}.
	 * @param ctx the parse tree
	 */
	void exitMethodProperty(FlowaidDSLParser.MethodPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterList(FlowaidDSLParser.ParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterList(FlowaidDSLParser.ParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(FlowaidDSLParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(FlowaidDSLParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#parameterAnnotation}.
	 * @param ctx the parse tree
	 */
	void enterParameterAnnotation(FlowaidDSLParser.ParameterAnnotationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#parameterAnnotation}.
	 * @param ctx the parse tree
	 */
	void exitParameterAnnotation(FlowaidDSLParser.ParameterAnnotationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#parameterType}.
	 * @param ctx the parse tree
	 */
	void enterParameterType(FlowaidDSLParser.ParameterTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#parameterType}.
	 * @param ctx the parse tree
	 */
	void exitParameterType(FlowaidDSLParser.ParameterTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#returnType}.
	 * @param ctx the parse tree
	 */
	void enterReturnType(FlowaidDSLParser.ReturnTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#returnType}.
	 * @param ctx the parse tree
	 */
	void exitReturnType(FlowaidDSLParser.ReturnTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void enterPrimitiveType(FlowaidDSLParser.PrimitiveTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void exitPrimitiveType(FlowaidDSLParser.PrimitiveTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#entityType}.
	 * @param ctx the parse tree
	 */
	void enterEntityType(FlowaidDSLParser.EntityTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#entityType}.
	 * @param ctx the parse tree
	 */
	void exitEntityType(FlowaidDSLParser.EntityTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#genericType}.
	 * @param ctx the parse tree
	 */
	void enterGenericType(FlowaidDSLParser.GenericTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#genericType}.
	 * @param ctx the parse tree
	 */
	void exitGenericType(FlowaidDSLParser.GenericTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#listSetGeneric}.
	 * @param ctx the parse tree
	 */
	void enterListSetGeneric(FlowaidDSLParser.ListSetGenericContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#listSetGeneric}.
	 * @param ctx the parse tree
	 */
	void exitListSetGeneric(FlowaidDSLParser.ListSetGenericContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#mapGeneric}.
	 * @param ctx the parse tree
	 */
	void enterMapGeneric(FlowaidDSLParser.MapGenericContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#mapGeneric}.
	 * @param ctx the parse tree
	 */
	void exitMapGeneric(FlowaidDSLParser.MapGenericContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#typeArgument}.
	 * @param ctx the parse tree
	 */
	void enterTypeArgument(FlowaidDSLParser.TypeArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#typeArgument}.
	 * @param ctx the parse tree
	 */
	void exitTypeArgument(FlowaidDSLParser.TypeArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#wildcard}.
	 * @param ctx the parse tree
	 */
	void enterWildcard(FlowaidDSLParser.WildcardContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#wildcard}.
	 * @param ctx the parse tree
	 */
	void exitWildcard(FlowaidDSLParser.WildcardContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#arrayType}.
	 * @param ctx the parse tree
	 */
	void enterArrayType(FlowaidDSLParser.ArrayTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#arrayType}.
	 * @param ctx the parse tree
	 */
	void exitArrayType(FlowaidDSLParser.ArrayTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#inlineEntity}.
	 * @param ctx the parse tree
	 */
	void enterInlineEntity(FlowaidDSLParser.InlineEntityContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#inlineEntity}.
	 * @param ctx the parse tree
	 */
	void exitInlineEntity(FlowaidDSLParser.InlineEntityContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#inlineEnum}.
	 * @param ctx the parse tree
	 */
	void enterInlineEnum(FlowaidDSLParser.InlineEnumContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#inlineEnum}.
	 * @param ctx the parse tree
	 */
	void exitInlineEnum(FlowaidDSLParser.InlineEnumContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#enumValueList}.
	 * @param ctx the parse tree
	 */
	void enterEnumValueList(FlowaidDSLParser.EnumValueListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#enumValueList}.
	 * @param ctx the parse tree
	 */
	void exitEnumValueList(FlowaidDSLParser.EnumValueListContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#fieldDeclarationList}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclarationList(FlowaidDSLParser.FieldDeclarationListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#fieldDeclarationList}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclarationList(FlowaidDSLParser.FieldDeclarationListContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclaration(FlowaidDSLParser.FieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclaration(FlowaidDSLParser.FieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#fieldType}.
	 * @param ctx the parse tree
	 */
	void enterFieldType(FlowaidDSLParser.FieldTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#fieldType}.
	 * @param ctx the parse tree
	 */
	void exitFieldType(FlowaidDSLParser.FieldTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(FlowaidDSLParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(FlowaidDSLParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#descriptionProperty}.
	 * @param ctx the parse tree
	 */
	void enterDescriptionProperty(FlowaidDSLParser.DescriptionPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#descriptionProperty}.
	 * @param ctx the parse tree
	 */
	void exitDescriptionProperty(FlowaidDSLParser.DescriptionPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#businessProperty}.
	 * @param ctx the parse tree
	 */
	void enterBusinessProperty(FlowaidDSLParser.BusinessPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#businessProperty}.
	 * @param ctx the parse tree
	 */
	void exitBusinessProperty(FlowaidDSLParser.BusinessPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#callsProperty}.
	 * @param ctx the parse tree
	 */
	void enterCallsProperty(FlowaidDSLParser.CallsPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#callsProperty}.
	 * @param ctx the parse tree
	 */
	void exitCallsProperty(FlowaidDSLParser.CallsPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#callReferenceList}.
	 * @param ctx the parse tree
	 */
	void enterCallReferenceList(FlowaidDSLParser.CallReferenceListContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#callReferenceList}.
	 * @param ctx the parse tree
	 */
	void exitCallReferenceList(FlowaidDSLParser.CallReferenceListContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#path}.
	 * @param ctx the parse tree
	 */
	void enterPath(FlowaidDSLParser.PathContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#path}.
	 * @param ctx the parse tree
	 */
	void exitPath(FlowaidDSLParser.PathContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#pathSegment}.
	 * @param ctx the parse tree
	 */
	void enterPathSegment(FlowaidDSLParser.PathSegmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#pathSegment}.
	 * @param ctx the parse tree
	 */
	void exitPathSegment(FlowaidDSLParser.PathSegmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(FlowaidDSLParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(FlowaidDSLParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#booleanLiteral}.
	 * @param ctx the parse tree
	 */
	void enterBooleanLiteral(FlowaidDSLParser.BooleanLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#booleanLiteral}.
	 * @param ctx the parse tree
	 */
	void exitBooleanLiteral(FlowaidDSLParser.BooleanLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link FlowaidDSLParser#nullLiteral}.
	 * @param ctx the parse tree
	 */
	void enterNullLiteral(FlowaidDSLParser.NullLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link FlowaidDSLParser#nullLiteral}.
	 * @param ctx the parse tree
	 */
	void exitNullLiteral(FlowaidDSLParser.NullLiteralContext ctx);
}