package com.flowaid.core.dsl.antlr4;// Generated from E:/Code/flowaid/flowaid-core/dsl/src/main/antlr4/FlowaidDSL.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FlowaidDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FlowaidDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#flowaidFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlowaidFile(FlowaidDSLParser.FlowaidFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#moduleFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleFile(FlowaidDSLParser.ModuleFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#moduleBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleBody(FlowaidDSLParser.ModuleBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#moduleProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleProperty(FlowaidDSLParser.ModulePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#identifierList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierList(FlowaidDSLParser.IdentifierListContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#serviceFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceFile(FlowaidDSLParser.ServiceFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#serviceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceBody(FlowaidDSLParser.ServiceBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#serviceProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServiceProperty(FlowaidDSLParser.ServicePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#servicePropertyContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitServicePropertyContent(FlowaidDSLParser.ServicePropertyContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#controllerFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitControllerFile(FlowaidDSLParser.ControllerFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#controllerBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitControllerBody(FlowaidDSLParser.ControllerBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#controllerProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitControllerProperty(FlowaidDSLParser.ControllerPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#controllerPropertyContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitControllerPropertyContent(FlowaidDSLParser.ControllerPropertyContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#basePathProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBasePathProperty(FlowaidDSLParser.BasePathPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#endpointDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndpointDeclaration(FlowaidDSLParser.EndpointDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#endpointBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndpointBlock(FlowaidDSLParser.EndpointBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#endpointBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndpointBody(FlowaidDSLParser.EndpointBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#endpointProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndpointProperty(FlowaidDSLParser.EndpointPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#delegatesProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDelegatesProperty(FlowaidDSLParser.DelegatesPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#delegateReference}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDelegateReference(FlowaidDSLParser.DelegateReferenceContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#entityFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEntityFile(FlowaidDSLParser.EntityFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#enumFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumFile(FlowaidDSLParser.EnumFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#utilFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUtilFile(FlowaidDSLParser.UtilFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#utilBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUtilBody(FlowaidDSLParser.UtilBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#utilProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUtilProperty(FlowaidDSLParser.UtilPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#utilPropertyContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUtilPropertyContent(FlowaidDSLParser.UtilPropertyContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#componentFile}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentFile(FlowaidDSLParser.ComponentFileContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentBody(FlowaidDSLParser.ComponentBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentProperty(FlowaidDSLParser.ComponentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#componentPropertyContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentPropertyContent(FlowaidDSLParser.ComponentPropertyContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(FlowaidDSLParser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#methodBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBlock(FlowaidDSLParser.MethodBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBody(FlowaidDSLParser.MethodBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#methodProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodProperty(FlowaidDSLParser.MethodPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterList(FlowaidDSLParser.ParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(FlowaidDSLParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#parameterAnnotation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterAnnotation(FlowaidDSLParser.ParameterAnnotationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#parameterType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterType(FlowaidDSLParser.ParameterTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#returnType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnType(FlowaidDSLParser.ReturnTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#primitiveType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitiveType(FlowaidDSLParser.PrimitiveTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#entityType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEntityType(FlowaidDSLParser.EntityTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#genericType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericType(FlowaidDSLParser.GenericTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#listSetGeneric}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListSetGeneric(FlowaidDSLParser.ListSetGenericContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#mapGeneric}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMapGeneric(FlowaidDSLParser.MapGenericContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#typeArgument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeArgument(FlowaidDSLParser.TypeArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#wildcard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWildcard(FlowaidDSLParser.WildcardContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#arrayType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayType(FlowaidDSLParser.ArrayTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#inlineEntity}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInlineEntity(FlowaidDSLParser.InlineEntityContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#inlineEnum}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInlineEnum(FlowaidDSLParser.InlineEnumContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#enumValueList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumValueList(FlowaidDSLParser.EnumValueListContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#fieldDeclarationList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDeclarationList(FlowaidDSLParser.FieldDeclarationListContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#fieldDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDeclaration(FlowaidDSLParser.FieldDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#fieldType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldType(FlowaidDSLParser.FieldTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(FlowaidDSLParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#descriptionProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDescriptionProperty(FlowaidDSLParser.DescriptionPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#businessProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBusinessProperty(FlowaidDSLParser.BusinessPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#callsProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallsProperty(FlowaidDSLParser.CallsPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#callReferenceList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallReferenceList(FlowaidDSLParser.CallReferenceListContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#path}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPath(FlowaidDSLParser.PathContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#pathSegment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPathSegment(FlowaidDSLParser.PathSegmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(FlowaidDSLParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#booleanLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanLiteral(FlowaidDSLParser.BooleanLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link FlowaidDSLParser#nullLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullLiteral(FlowaidDSLParser.NullLiteralContext ctx);
}