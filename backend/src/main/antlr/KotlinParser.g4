/**
 * Kotlin Parser Grammar for ANTLR v4 (Simplified Version for CodeMapper)
 */

parser grammar KotlinParser;

options {
    tokenVocab = KotlinLexer;
}

// Entry point
kotlinFile
    : NL* packageHeader? importList? topLevelObject* EOF
    ;

packageHeader
    : PACKAGE identifier SEMICOLON? NL*
    ;

importList
    : importHeader*
    ;

importHeader
    : IMPORT identifier (DOT STAR)? SEMICOLON? NL*
    ;

topLevelObject
    : declaration
    ;

declaration
    : classDeclaration
    | objectDeclaration
    | functionDeclaration
    | propertyDeclaration
    | typeAlias
    | enumDeclaration
    | interfaceDeclaration
    ;

modifiers
    : modifier*
    ;

modifier
    : PUBLIC
    | PRIVATE
    | PROTECTED
    | INTERNAL
    | OPEN
    | FINAL
    | ABSTRACT
    | OVERRIDE
    | DATA
    | SEALED
    | COMPANION
    ;

classDeclaration
    : modifiers? CLASS NL* Identifier (NL* typeParameters)? (NL* primaryConstructor)? 
      (NL* COLON NL* superTypes)? (NL* classBody)?
    ;

interfaceDeclaration
    : modifiers? INTERFACE NL* Identifier (NL* typeParameters)? 
      (NL* COLON NL* superTypes)? (NL* classBody)?
    ;

enumDeclaration
    : modifiers? ENUM CLASS NL* Identifier (NL* typeParameters)? 
      (NL* primaryConstructor)? (NL* COLON NL* superTypes)? (NL* enumClassBody)?
    ;

objectDeclaration
    : modifiers? OBJECT NL* Identifier (NL* COLON NL* superTypes)? (NL* classBody)?
    ;

primaryConstructor
    : CONSTRUCTOR? NL* classParameters
    ;

classParameters
    : LPAREN NL* (classParameter (NL* COMMA NL* classParameter)*)? NL* RPAREN
    ;

classParameter
    : modifiers? (VAL | VAR)? NL* Identifier NL* COLON NL* type (NL* ASSIGNMENT NL* expression)?
    ;

superTypes
    : superType (NL* COMMA NL* superType)*
    ;

superType
    : type
    ;

classBody
    : LCURL NL* classMemberDeclarations NL* RCURL
    ;

enumClassBody
    : LCURL NL* enumEntries? (NL* SEMICOLON NL* classMemberDeclarations)? NL* RCURL
    ;

enumEntries
    : enumEntry (NL* COMMA NL* enumEntry)* NL* COMMA?
    ;

enumEntry
    : modifiers? NL* Identifier (NL* valueArguments)? (NL* classBody)?
    ;

classMemberDeclarations
    : classMemberDeclaration*
    ;

classMemberDeclaration
    : declaration
    | companionObject
    | anonymousInitializer
    | secondaryConstructor
    ;

companionObject
    : modifiers? COMPANION OBJECT (NL* Identifier)? (NL* COLON NL* superTypes)? (NL* classBody)?
    ;

anonymousInitializer
    : INIT NL* block
    ;

secondaryConstructor
    : modifiers? CONSTRUCTOR NL* valueParameters (NL* COLON NL* constructorDelegationCall)? (NL* block)?
    ;

functionDeclaration
    : modifiers? FUN (NL* typeParameters)? (NL* receiverType NL* DOT)? NL* Identifier 
      NL* valueParameters (NL* COLON NL* type)? (NL* functionBody)?
    ;

propertyDeclaration
    : modifiers? (VAL | VAR) (NL* typeParameters)? (NL* receiverType NL* DOT)? NL* 
      variableDeclaration (NL* COLON NL* type)? (NL* ASSIGNMENT NL* expression)?
      (NL* propertyDelegate)? NL* (getter? (NL* setter)? | setter? (NL* getter)?)
    ;

variableDeclaration
    : Identifier
    ;

getter
    : modifiers? GET NL* (LPAREN NL* RPAREN (NL* COLON NL* type)? NL* functionBody | functionBody)
    ;

setter
    : modifiers? SET NL* (LPAREN NL* setterParameter NL* RPAREN NL* functionBody | functionBody)
    ;

setterParameter
    : modifiers? Identifier (NL* COLON NL* type)?
    ;

valueParameters
    : LPAREN NL* (valueParameter (NL* COMMA NL* valueParameter)*)? NL* RPAREN
    ;

valueParameter
    : modifiers? Identifier NL* COLON NL* type (NL* ASSIGNMENT NL* expression)?
    ;

functionBody
    : block
    | ASSIGNMENT NL* expression
    ;

block
    : LCURL NL* statements NL* RCURL
    ;

statements
    : (statement (NL+ statement)* NL*)?
    ;

statement
    : expression
    ;

expression
    : primaryExpression
    ;

primaryExpression
    : Identifier
    | StringLiteral
    | IntegerLiteral
    | LPAREN NL* expression NL* RPAREN
    ;

type
    : Identifier (NL* typeArguments)? (NL* QUESTION)?
    ;

typeArguments
    : LSQUARE NL* typeProjection (NL* COMMA NL* typeProjection)* NL* RSQUARE
    ;

typeProjection
    : type
    ;

receiverType
    : Identifier
    ;

typeParameters
    : LSQUARE NL* typeParameter (NL* COMMA NL* typeParameter)* NL* RSQUARE
    ;

typeParameter
    : modifiers? NL* Identifier (NL* COLON NL* type)?
    ;

valueArguments
    : LPAREN NL* (valueArgument (NL* COMMA NL* valueArgument)*)? NL* RPAREN
    ;

valueArgument
    : (Identifier NL* ASSIGNMENT NL*)? NL* expression
    ;

constructorDelegationCall
    : Identifier NL* valueArguments
    ;

propertyDelegate
    : ASSIGNMENT NL* expression
    ;

typeAlias
    : modifiers? TYPEALIAS NL* Identifier (NL* typeParameters)? NL* ASSIGNMENT NL* type
    ;

identifier
    : Identifier (DOT Identifier)*
    ;