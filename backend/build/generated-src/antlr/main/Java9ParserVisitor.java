// Generated from Java9Parser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Java9Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Java9ParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Java9Parser#compilationUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompilationUnit(Java9Parser.CompilationUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#packageDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPackageDeclaration(Java9Parser.PackageDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#importDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportDeclaration(Java9Parser.ImportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeDeclaration(Java9Parser.TypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotation(Java9Parser.AnnotationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#elementValuePairs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementValuePairs(Java9Parser.ElementValuePairsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#elementValuePair}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementValuePair(Java9Parser.ElementValuePairContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#elementValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementValue(Java9Parser.ElementValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#elementValueArrayInitializer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementValueArrayInitializer(Java9Parser.ElementValueArrayInitializerContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(Java9Parser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeParameters(Java9Parser.TypeParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeParameter(Java9Parser.TypeParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeBound}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeBound(Java9Parser.TypeBoundContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#enumDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDeclaration(Java9Parser.EnumDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#enumConstants}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumConstants(Java9Parser.EnumConstantsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#enumConstant}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumConstant(Java9Parser.EnumConstantContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#enumBodyDeclarations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumBodyDeclarations(Java9Parser.EnumBodyDeclarationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDeclaration(Java9Parser.InterfaceDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(Java9Parser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceBody(Java9Parser.InterfaceBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classBodyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBodyDeclaration(Java9Parser.ClassBodyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#memberDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberDeclaration(Java9Parser.MemberDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDeclaration(Java9Parser.MethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#methodHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodHeader(Java9Parser.MethodHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#methodBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodBody(Java9Parser.MethodBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeTypeOrVoid}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeTypeOrVoid(Java9Parser.TypeTypeOrVoidContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#genericMethodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericMethodDeclaration(Java9Parser.GenericMethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#genericConstructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericConstructorDeclaration(Java9Parser.GenericConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#constructorDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDeclaration(Java9Parser.ConstructorDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#constructorBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorBody(Java9Parser.ConstructorBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#explicitConstructorInvocation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplicitConstructorInvocation(Java9Parser.ExplicitConstructorInvocationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#qualifiedNameList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifiedNameList(Java9Parser.QualifiedNameListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#formalParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalParameters(Java9Parser.FormalParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#formalParameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalParameterList(Java9Parser.FormalParameterListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#formalParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalParameter(Java9Parser.FormalParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#lastFormalParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLastFormalParameter(Java9Parser.LastFormalParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#variableModifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableModifier(Java9Parser.VariableModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#qualifiedName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQualifiedName(Java9Parser.QualifiedNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#fieldDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDeclaration(Java9Parser.FieldDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#variableDeclarators}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarators(Java9Parser.VariableDeclaratorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#variableDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclarator(Java9Parser.VariableDeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#variableDeclaratorId}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaratorId(Java9Parser.VariableDeclaratorIdContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#variableInitializer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableInitializer(Java9Parser.VariableInitializerContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#arrayInitializer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayInitializer(Java9Parser.ArrayInitializerContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classOrInterfaceModifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassOrInterfaceModifier(Java9Parser.ClassOrInterfaceModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModifier(Java9Parser.ModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeList(Java9Parser.TypeListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeType(Java9Parser.TypeTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classOrInterfaceType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassOrInterfaceType(Java9Parser.ClassOrInterfaceTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#primitiveType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitiveType(Java9Parser.PrimitiveTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeArguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeArguments(Java9Parser.TypeArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeArgument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeArgument(Java9Parser.TypeArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#nonWildcardTypeArguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNonWildcardTypeArguments(Java9Parser.NonWildcardTypeArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceBodyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceBodyDeclaration(Java9Parser.InterfaceBodyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceMemberDeclaration(Java9Parser.InterfaceMemberDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceMethodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceMethodDeclaration(Java9Parser.InterfaceMethodDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceMethodModifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceMethodModifier(Java9Parser.InterfaceMethodModifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceCommonBodyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceCommonBodyDeclaration(Java9Parser.InterfaceCommonBodyDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#interfaceFieldDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceFieldDeclaration(Java9Parser.InterfaceFieldDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationTypeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationTypeDeclaration(Java9Parser.AnnotationTypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationTypeBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationTypeBody(Java9Parser.AnnotationTypeBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationTypeElementDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationTypeElementDeclaration(Java9Parser.AnnotationTypeElementDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationTypeElementRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationTypeElementRest(Java9Parser.AnnotationTypeElementRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationMethodOrConstantRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationMethodOrConstantRest(Java9Parser.AnnotationMethodOrConstantRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationMethodRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationMethodRest(Java9Parser.AnnotationMethodRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#annotationConstantRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnnotationConstantRest(Java9Parser.AnnotationConstantRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#defaultValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultValue(Java9Parser.DefaultValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(Java9Parser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#blockStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatement(Java9Parser.BlockStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalVariableDeclaration(Java9Parser.LocalVariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#localTypeDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalTypeDeclaration(Java9Parser.LocalTypeDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(Java9Parser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(Java9Parser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#catchType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchType(Java9Parser.CatchTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#finallyBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyBlock(Java9Parser.FinallyBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#resourceSpecification}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResourceSpecification(Java9Parser.ResourceSpecificationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#resources}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResources(Java9Parser.ResourcesContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#resource}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResource(Java9Parser.ResourceContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#switchBlockStatementGroup}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchBlockStatementGroup(Java9Parser.SwitchBlockStatementGroupContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#switchLabel}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchLabel(Java9Parser.SwitchLabelContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#forControl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForControl(Java9Parser.ForControlContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(Java9Parser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#enhancedForControl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnhancedForControl(Java9Parser.EnhancedForControlContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#forUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForUpdate(Java9Parser.ForUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#parExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParExpression(Java9Parser.ParExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#expressionList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionList(Java9Parser.ExpressionListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Java9Parser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#lambdaExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdaExpression(Java9Parser.LambdaExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#lambdaParameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdaParameters(Java9Parser.LambdaParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#lambdaBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLambdaBody(Java9Parser.LambdaBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(Java9Parser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#creator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreator(Java9Parser.CreatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#createdName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreatedName(Java9Parser.CreatedNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#innerCreator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInnerCreator(Java9Parser.InnerCreatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#arrayCreatorRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayCreatorRest(Java9Parser.ArrayCreatorRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#classCreatorRest}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassCreatorRest(Java9Parser.ClassCreatorRestContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#explicitGenericInvocation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplicitGenericInvocation(Java9Parser.ExplicitGenericInvocationContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#typeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeArgumentsOrDiamond(Java9Parser.TypeArgumentsOrDiamondContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#nonWildcardTypeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNonWildcardTypeArgumentsOrDiamond(Java9Parser.NonWildcardTypeArgumentsOrDiamondContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#explicitGenericInvocationSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExplicitGenericInvocationSuffix(Java9Parser.ExplicitGenericInvocationSuffixContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(Java9Parser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#superSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSuperSuffix(Java9Parser.SuperSuffixContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#methodCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodCall(Java9Parser.MethodCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(Java9Parser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#expressionName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionName(Java9Parser.ExpressionNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Java9Parser#ambiguousName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAmbiguousName(Java9Parser.AmbiguousNameContext ctx);
}