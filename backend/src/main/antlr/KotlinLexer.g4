/**
 * Kotlin Grammar for ANTLR v4 (Simplified Version for CodeMapper)
 */

lexer grammar KotlinLexer;

// Comments
LineComment: '//' ~[\r\n]* -> skip;
DelimitedComment: '/*' .*? '*/' -> skip;

// Whitespace
WS: [\u0020\u0009\u000C]+ -> skip;
NL: '\r'? '\n';

// Keywords
PACKAGE: 'package';
IMPORT: 'import';
CLASS: 'class';
INTERFACE: 'interface';
OBJECT: 'object';
ENUM: 'enum';
FUN: 'fun';
VAL: 'val';
VAR: 'var';
PUBLIC: 'public';
PRIVATE: 'private';
PROTECTED: 'protected';
INTERNAL: 'internal';
OPEN: 'open';
FINAL: 'final';
ABSTRACT: 'abstract';
OVERRIDE: 'override';
DATA: 'data';
SEALED: 'sealed';
COMPANION: 'companion';
INIT: 'init';
CONSTRUCTOR: 'constructor';
GET: 'get';
SET: 'set';
TYPEALIAS: 'typealias';
STAR: '*';

// Separators & Operations
DOT: '.';
COMMA: ',';
LPAREN: '(';
RPAREN: ')';
LSQUARE: '[';
RSQUARE: ']';
LCURL: '{';
RCURL: '}';
COLON: ':';
SEMICOLON: ';';
ASSIGNMENT: '=';
QUESTION: '?';
ARROW: '->';

// Literals
StringLiteral: '"' (~["\\\r\n] | EscapeSequence)* '"';
fragment EscapeSequence: '\\' [btnfr"'\\];

IntegerLiteral: DecimalNumeral;
fragment DecimalNumeral: '0' | [1-9] [0-9]*;

// Identifiers
Identifier: [a-zA-Z_] [a-zA-Z0-9_]*;