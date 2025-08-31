// Generated from Java9Parser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Java9Parser}.
 */
public interface Java9ParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Java9Parser#compilationUnit}.
	 * @param ctx the parse tree
	 */
	void enterCompilationUnit(Java9Parser.CompilationUnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#compilationUnit}.
	 * @param ctx the parse tree
	 */
	void exitCompilationUnit(Java9Parser.CompilationUnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#packageDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPackageDeclaration(Java9Parser.PackageDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#packageDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPackageDeclaration(Java9Parser.PackageDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterImportDeclaration(Java9Parser.ImportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitImportDeclaration(Java9Parser.ImportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterTypeDeclaration(Java9Parser.TypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitTypeDeclaration(Java9Parser.TypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotation}.
	 * @param ctx the parse tree
	 */
	void enterAnnotation(Java9Parser.AnnotationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotation}.
	 * @param ctx the parse tree
	 */
	void exitAnnotation(Java9Parser.AnnotationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#elementValuePairs}.
	 * @param ctx the parse tree
	 */
	void enterElementValuePairs(Java9Parser.ElementValuePairsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#elementValuePairs}.
	 * @param ctx the parse tree
	 */
	void exitElementValuePairs(Java9Parser.ElementValuePairsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#elementValuePair}.
	 * @param ctx the parse tree
	 */
	void enterElementValuePair(Java9Parser.ElementValuePairContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#elementValuePair}.
	 * @param ctx the parse tree
	 */
	void exitElementValuePair(Java9Parser.ElementValuePairContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#elementValue}.
	 * @param ctx the parse tree
	 */
	void enterElementValue(Java9Parser.ElementValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#elementValue}.
	 * @param ctx the parse tree
	 */
	void exitElementValue(Java9Parser.ElementValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#elementValueArrayInitializer}.
	 * @param ctx the parse tree
	 */
	void enterElementValueArrayInitializer(Java9Parser.ElementValueArrayInitializerContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#elementValueArrayInitializer}.
	 * @param ctx the parse tree
	 */
	void exitElementValueArrayInitializer(Java9Parser.ElementValueArrayInitializerContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(Java9Parser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(Java9Parser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeParameters}.
	 * @param ctx the parse tree
	 */
	void enterTypeParameters(Java9Parser.TypeParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeParameters}.
	 * @param ctx the parse tree
	 */
	void exitTypeParameters(Java9Parser.TypeParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeParameter}.
	 * @param ctx the parse tree
	 */
	void enterTypeParameter(Java9Parser.TypeParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeParameter}.
	 * @param ctx the parse tree
	 */
	void exitTypeParameter(Java9Parser.TypeParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeBound}.
	 * @param ctx the parse tree
	 */
	void enterTypeBound(Java9Parser.TypeBoundContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeBound}.
	 * @param ctx the parse tree
	 */
	void exitTypeBound(Java9Parser.TypeBoundContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterEnumDeclaration(Java9Parser.EnumDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#enumDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitEnumDeclaration(Java9Parser.EnumDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#enumConstants}.
	 * @param ctx the parse tree
	 */
	void enterEnumConstants(Java9Parser.EnumConstantsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#enumConstants}.
	 * @param ctx the parse tree
	 */
	void exitEnumConstants(Java9Parser.EnumConstantsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#enumConstant}.
	 * @param ctx the parse tree
	 */
	void enterEnumConstant(Java9Parser.EnumConstantContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#enumConstant}.
	 * @param ctx the parse tree
	 */
	void exitEnumConstant(Java9Parser.EnumConstantContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#enumBodyDeclarations}.
	 * @param ctx the parse tree
	 */
	void enterEnumBodyDeclarations(Java9Parser.EnumBodyDeclarationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#enumBodyDeclarations}.
	 * @param ctx the parse tree
	 */
	void exitEnumBodyDeclarations(Java9Parser.EnumBodyDeclarationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDeclaration(Java9Parser.InterfaceDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDeclaration(Java9Parser.InterfaceDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(Java9Parser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(Java9Parser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceBody(Java9Parser.InterfaceBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceBody}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceBody(Java9Parser.InterfaceBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassBodyDeclaration(Java9Parser.ClassBodyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassBodyDeclaration(Java9Parser.ClassBodyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#memberDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMemberDeclaration(Java9Parser.MemberDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#memberDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMemberDeclaration(Java9Parser.MemberDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterMethodDeclaration(Java9Parser.MethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitMethodDeclaration(Java9Parser.MethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#methodHeader}.
	 * @param ctx the parse tree
	 */
	void enterMethodHeader(Java9Parser.MethodHeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#methodHeader}.
	 * @param ctx the parse tree
	 */
	void exitMethodHeader(Java9Parser.MethodHeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#methodBody}.
	 * @param ctx the parse tree
	 */
	void enterMethodBody(Java9Parser.MethodBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#methodBody}.
	 * @param ctx the parse tree
	 */
	void exitMethodBody(Java9Parser.MethodBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeTypeOrVoid}.
	 * @param ctx the parse tree
	 */
	void enterTypeTypeOrVoid(Java9Parser.TypeTypeOrVoidContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeTypeOrVoid}.
	 * @param ctx the parse tree
	 */
	void exitTypeTypeOrVoid(Java9Parser.TypeTypeOrVoidContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#genericMethodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterGenericMethodDeclaration(Java9Parser.GenericMethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#genericMethodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitGenericMethodDeclaration(Java9Parser.GenericMethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#genericConstructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterGenericConstructorDeclaration(Java9Parser.GenericConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#genericConstructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitGenericConstructorDeclaration(Java9Parser.GenericConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(Java9Parser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(Java9Parser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#constructorBody}.
	 * @param ctx the parse tree
	 */
	void enterConstructorBody(Java9Parser.ConstructorBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#constructorBody}.
	 * @param ctx the parse tree
	 */
	void exitConstructorBody(Java9Parser.ConstructorBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#explicitConstructorInvocation}.
	 * @param ctx the parse tree
	 */
	void enterExplicitConstructorInvocation(Java9Parser.ExplicitConstructorInvocationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#explicitConstructorInvocation}.
	 * @param ctx the parse tree
	 */
	void exitExplicitConstructorInvocation(Java9Parser.ExplicitConstructorInvocationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#qualifiedNameList}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedNameList(Java9Parser.QualifiedNameListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#qualifiedNameList}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedNameList(Java9Parser.QualifiedNameListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameters(Java9Parser.FormalParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#formalParameters}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameters(Java9Parser.FormalParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#formalParameterList}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameterList(Java9Parser.FormalParameterListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#formalParameterList}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameterList(Java9Parser.FormalParameterListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#formalParameter}.
	 * @param ctx the parse tree
	 */
	void enterFormalParameter(Java9Parser.FormalParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#formalParameter}.
	 * @param ctx the parse tree
	 */
	void exitFormalParameter(Java9Parser.FormalParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#lastFormalParameter}.
	 * @param ctx the parse tree
	 */
	void enterLastFormalParameter(Java9Parser.LastFormalParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#lastFormalParameter}.
	 * @param ctx the parse tree
	 */
	void exitLastFormalParameter(Java9Parser.LastFormalParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#variableModifier}.
	 * @param ctx the parse tree
	 */
	void enterVariableModifier(Java9Parser.VariableModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#variableModifier}.
	 * @param ctx the parse tree
	 */
	void exitVariableModifier(Java9Parser.VariableModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void enterQualifiedName(Java9Parser.QualifiedNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#qualifiedName}.
	 * @param ctx the parse tree
	 */
	void exitQualifiedName(Java9Parser.QualifiedNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFieldDeclaration(Java9Parser.FieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#fieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFieldDeclaration(Java9Parser.FieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#variableDeclarators}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarators(Java9Parser.VariableDeclaratorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#variableDeclarators}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarators(Java9Parser.VariableDeclaratorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclarator(Java9Parser.VariableDeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclarator(Java9Parser.VariableDeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#variableDeclaratorId}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaratorId(Java9Parser.VariableDeclaratorIdContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#variableDeclaratorId}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaratorId(Java9Parser.VariableDeclaratorIdContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#variableInitializer}.
	 * @param ctx the parse tree
	 */
	void enterVariableInitializer(Java9Parser.VariableInitializerContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#variableInitializer}.
	 * @param ctx the parse tree
	 */
	void exitVariableInitializer(Java9Parser.VariableInitializerContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#arrayInitializer}.
	 * @param ctx the parse tree
	 */
	void enterArrayInitializer(Java9Parser.ArrayInitializerContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#arrayInitializer}.
	 * @param ctx the parse tree
	 */
	void exitArrayInitializer(Java9Parser.ArrayInitializerContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classOrInterfaceModifier}.
	 * @param ctx the parse tree
	 */
	void enterClassOrInterfaceModifier(Java9Parser.ClassOrInterfaceModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classOrInterfaceModifier}.
	 * @param ctx the parse tree
	 */
	void exitClassOrInterfaceModifier(Java9Parser.ClassOrInterfaceModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterModifier(Java9Parser.ModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitModifier(Java9Parser.ModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeList}.
	 * @param ctx the parse tree
	 */
	void enterTypeList(Java9Parser.TypeListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeList}.
	 * @param ctx the parse tree
	 */
	void exitTypeList(Java9Parser.TypeListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeType}.
	 * @param ctx the parse tree
	 */
	void enterTypeType(Java9Parser.TypeTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeType}.
	 * @param ctx the parse tree
	 */
	void exitTypeType(Java9Parser.TypeTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classOrInterfaceType}.
	 * @param ctx the parse tree
	 */
	void enterClassOrInterfaceType(Java9Parser.ClassOrInterfaceTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classOrInterfaceType}.
	 * @param ctx the parse tree
	 */
	void exitClassOrInterfaceType(Java9Parser.ClassOrInterfaceTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void enterPrimitiveType(Java9Parser.PrimitiveTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#primitiveType}.
	 * @param ctx the parse tree
	 */
	void exitPrimitiveType(Java9Parser.PrimitiveTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeArguments}.
	 * @param ctx the parse tree
	 */
	void enterTypeArguments(Java9Parser.TypeArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeArguments}.
	 * @param ctx the parse tree
	 */
	void exitTypeArguments(Java9Parser.TypeArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeArgument}.
	 * @param ctx the parse tree
	 */
	void enterTypeArgument(Java9Parser.TypeArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeArgument}.
	 * @param ctx the parse tree
	 */
	void exitTypeArgument(Java9Parser.TypeArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#nonWildcardTypeArguments}.
	 * @param ctx the parse tree
	 */
	void enterNonWildcardTypeArguments(Java9Parser.NonWildcardTypeArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#nonWildcardTypeArguments}.
	 * @param ctx the parse tree
	 */
	void exitNonWildcardTypeArguments(Java9Parser.NonWildcardTypeArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceBodyDeclaration(Java9Parser.InterfaceBodyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceBodyDeclaration(Java9Parser.InterfaceBodyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceMemberDeclaration(Java9Parser.InterfaceMemberDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceMemberDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceMemberDeclaration(Java9Parser.InterfaceMemberDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceMethodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceMethodDeclaration(Java9Parser.InterfaceMethodDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceMethodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceMethodDeclaration(Java9Parser.InterfaceMethodDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceMethodModifier}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceMethodModifier(Java9Parser.InterfaceMethodModifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceMethodModifier}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceMethodModifier(Java9Parser.InterfaceMethodModifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceCommonBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceCommonBodyDeclaration(Java9Parser.InterfaceCommonBodyDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceCommonBodyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceCommonBodyDeclaration(Java9Parser.InterfaceCommonBodyDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#interfaceFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceFieldDeclaration(Java9Parser.InterfaceFieldDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#interfaceFieldDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceFieldDeclaration(Java9Parser.InterfaceFieldDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationTypeDeclaration(Java9Parser.AnnotationTypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationTypeDeclaration(Java9Parser.AnnotationTypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationTypeBody}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationTypeBody(Java9Parser.AnnotationTypeBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationTypeBody}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationTypeBody(Java9Parser.AnnotationTypeBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationTypeElementDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationTypeElementDeclaration(Java9Parser.AnnotationTypeElementDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationTypeElementDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationTypeElementDeclaration(Java9Parser.AnnotationTypeElementDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationTypeElementRest}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationTypeElementRest(Java9Parser.AnnotationTypeElementRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationTypeElementRest}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationTypeElementRest(Java9Parser.AnnotationTypeElementRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationMethodOrConstantRest}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationMethodOrConstantRest(Java9Parser.AnnotationMethodOrConstantRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationMethodOrConstantRest}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationMethodOrConstantRest(Java9Parser.AnnotationMethodOrConstantRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationMethodRest}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationMethodRest(Java9Parser.AnnotationMethodRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationMethodRest}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationMethodRest(Java9Parser.AnnotationMethodRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#annotationConstantRest}.
	 * @param ctx the parse tree
	 */
	void enterAnnotationConstantRest(Java9Parser.AnnotationConstantRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#annotationConstantRest}.
	 * @param ctx the parse tree
	 */
	void exitAnnotationConstantRest(Java9Parser.AnnotationConstantRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#defaultValue}.
	 * @param ctx the parse tree
	 */
	void enterDefaultValue(Java9Parser.DefaultValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#defaultValue}.
	 * @param ctx the parse tree
	 */
	void exitDefaultValue(Java9Parser.DefaultValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(Java9Parser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(Java9Parser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatement(Java9Parser.BlockStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#blockStatement}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatement(Java9Parser.BlockStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLocalVariableDeclaration(Java9Parser.LocalVariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#localVariableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLocalVariableDeclaration(Java9Parser.LocalVariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#localTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLocalTypeDeclaration(Java9Parser.LocalTypeDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#localTypeDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLocalTypeDeclaration(Java9Parser.LocalTypeDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(Java9Parser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(Java9Parser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(Java9Parser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(Java9Parser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#catchType}.
	 * @param ctx the parse tree
	 */
	void enterCatchType(Java9Parser.CatchTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#catchType}.
	 * @param ctx the parse tree
	 */
	void exitCatchType(Java9Parser.CatchTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#finallyBlock}.
	 * @param ctx the parse tree
	 */
	void enterFinallyBlock(Java9Parser.FinallyBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#finallyBlock}.
	 * @param ctx the parse tree
	 */
	void exitFinallyBlock(Java9Parser.FinallyBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#resourceSpecification}.
	 * @param ctx the parse tree
	 */
	void enterResourceSpecification(Java9Parser.ResourceSpecificationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#resourceSpecification}.
	 * @param ctx the parse tree
	 */
	void exitResourceSpecification(Java9Parser.ResourceSpecificationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#resources}.
	 * @param ctx the parse tree
	 */
	void enterResources(Java9Parser.ResourcesContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#resources}.
	 * @param ctx the parse tree
	 */
	void exitResources(Java9Parser.ResourcesContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#resource}.
	 * @param ctx the parse tree
	 */
	void enterResource(Java9Parser.ResourceContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#resource}.
	 * @param ctx the parse tree
	 */
	void exitResource(Java9Parser.ResourceContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#switchBlockStatementGroup}.
	 * @param ctx the parse tree
	 */
	void enterSwitchBlockStatementGroup(Java9Parser.SwitchBlockStatementGroupContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#switchBlockStatementGroup}.
	 * @param ctx the parse tree
	 */
	void exitSwitchBlockStatementGroup(Java9Parser.SwitchBlockStatementGroupContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#switchLabel}.
	 * @param ctx the parse tree
	 */
	void enterSwitchLabel(Java9Parser.SwitchLabelContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#switchLabel}.
	 * @param ctx the parse tree
	 */
	void exitSwitchLabel(Java9Parser.SwitchLabelContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#forControl}.
	 * @param ctx the parse tree
	 */
	void enterForControl(Java9Parser.ForControlContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#forControl}.
	 * @param ctx the parse tree
	 */
	void exitForControl(Java9Parser.ForControlContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(Java9Parser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(Java9Parser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#enhancedForControl}.
	 * @param ctx the parse tree
	 */
	void enterEnhancedForControl(Java9Parser.EnhancedForControlContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#enhancedForControl}.
	 * @param ctx the parse tree
	 */
	void exitEnhancedForControl(Java9Parser.EnhancedForControlContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void enterForUpdate(Java9Parser.ForUpdateContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void exitForUpdate(Java9Parser.ForUpdateContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#parExpression}.
	 * @param ctx the parse tree
	 */
	void enterParExpression(Java9Parser.ParExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#parExpression}.
	 * @param ctx the parse tree
	 */
	void exitParExpression(Java9Parser.ParExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#expressionList}.
	 * @param ctx the parse tree
	 */
	void enterExpressionList(Java9Parser.ExpressionListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#expressionList}.
	 * @param ctx the parse tree
	 */
	void exitExpressionList(Java9Parser.ExpressionListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Java9Parser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Java9Parser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#lambdaExpression}.
	 * @param ctx the parse tree
	 */
	void enterLambdaExpression(Java9Parser.LambdaExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#lambdaExpression}.
	 * @param ctx the parse tree
	 */
	void exitLambdaExpression(Java9Parser.LambdaExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#lambdaParameters}.
	 * @param ctx the parse tree
	 */
	void enterLambdaParameters(Java9Parser.LambdaParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#lambdaParameters}.
	 * @param ctx the parse tree
	 */
	void exitLambdaParameters(Java9Parser.LambdaParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#lambdaBody}.
	 * @param ctx the parse tree
	 */
	void enterLambdaBody(Java9Parser.LambdaBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#lambdaBody}.
	 * @param ctx the parse tree
	 */
	void exitLambdaBody(Java9Parser.LambdaBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(Java9Parser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(Java9Parser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#creator}.
	 * @param ctx the parse tree
	 */
	void enterCreator(Java9Parser.CreatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#creator}.
	 * @param ctx the parse tree
	 */
	void exitCreator(Java9Parser.CreatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#createdName}.
	 * @param ctx the parse tree
	 */
	void enterCreatedName(Java9Parser.CreatedNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#createdName}.
	 * @param ctx the parse tree
	 */
	void exitCreatedName(Java9Parser.CreatedNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#innerCreator}.
	 * @param ctx the parse tree
	 */
	void enterInnerCreator(Java9Parser.InnerCreatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#innerCreator}.
	 * @param ctx the parse tree
	 */
	void exitInnerCreator(Java9Parser.InnerCreatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#arrayCreatorRest}.
	 * @param ctx the parse tree
	 */
	void enterArrayCreatorRest(Java9Parser.ArrayCreatorRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#arrayCreatorRest}.
	 * @param ctx the parse tree
	 */
	void exitArrayCreatorRest(Java9Parser.ArrayCreatorRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#classCreatorRest}.
	 * @param ctx the parse tree
	 */
	void enterClassCreatorRest(Java9Parser.ClassCreatorRestContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#classCreatorRest}.
	 * @param ctx the parse tree
	 */
	void exitClassCreatorRest(Java9Parser.ClassCreatorRestContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#explicitGenericInvocation}.
	 * @param ctx the parse tree
	 */
	void enterExplicitGenericInvocation(Java9Parser.ExplicitGenericInvocationContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#explicitGenericInvocation}.
	 * @param ctx the parse tree
	 */
	void exitExplicitGenericInvocation(Java9Parser.ExplicitGenericInvocationContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#typeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 */
	void enterTypeArgumentsOrDiamond(Java9Parser.TypeArgumentsOrDiamondContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#typeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 */
	void exitTypeArgumentsOrDiamond(Java9Parser.TypeArgumentsOrDiamondContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#nonWildcardTypeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 */
	void enterNonWildcardTypeArgumentsOrDiamond(Java9Parser.NonWildcardTypeArgumentsOrDiamondContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#nonWildcardTypeArgumentsOrDiamond}.
	 * @param ctx the parse tree
	 */
	void exitNonWildcardTypeArgumentsOrDiamond(Java9Parser.NonWildcardTypeArgumentsOrDiamondContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#explicitGenericInvocationSuffix}.
	 * @param ctx the parse tree
	 */
	void enterExplicitGenericInvocationSuffix(Java9Parser.ExplicitGenericInvocationSuffixContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#explicitGenericInvocationSuffix}.
	 * @param ctx the parse tree
	 */
	void exitExplicitGenericInvocationSuffix(Java9Parser.ExplicitGenericInvocationSuffixContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(Java9Parser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(Java9Parser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#superSuffix}.
	 * @param ctx the parse tree
	 */
	void enterSuperSuffix(Java9Parser.SuperSuffixContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#superSuffix}.
	 * @param ctx the parse tree
	 */
	void exitSuperSuffix(Java9Parser.SuperSuffixContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#methodCall}.
	 * @param ctx the parse tree
	 */
	void enterMethodCall(Java9Parser.MethodCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#methodCall}.
	 * @param ctx the parse tree
	 */
	void exitMethodCall(Java9Parser.MethodCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(Java9Parser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(Java9Parser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#expressionName}.
	 * @param ctx the parse tree
	 */
	void enterExpressionName(Java9Parser.ExpressionNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#expressionName}.
	 * @param ctx the parse tree
	 */
	void exitExpressionName(Java9Parser.ExpressionNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Java9Parser#ambiguousName}.
	 * @param ctx the parse tree
	 */
	void enterAmbiguousName(Java9Parser.AmbiguousNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Java9Parser#ambiguousName}.
	 * @param ctx the parse tree
	 */
	void exitAmbiguousName(Java9Parser.AmbiguousNameContext ctx);
}