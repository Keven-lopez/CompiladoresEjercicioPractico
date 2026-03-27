lexer grammar MyLexer;

@header {
package ANTLR.kl;
}

IF       : [Ii][Ff] ;
ELSE     : [Ee][Ll][Ss][Ee] ;
FOR      : [Ff][Oo][Rr] ;
PRINT    : [Pp][Rr][Ii][Nn][Tt] ;
INT      : [Ii][Nn][Tt] ;


ASDFG_KW
    : [asdfg][asdfg][asdfg][asdfg][asdfg]
    ;

STRING
    : '"' (~["\r\n"])* '"'
    ;

ID
    : [a-zA-Z][a-zA-Z0-9]*
    ;

NUMBER
    : [0-9]+
    ;

PLUS      : '+' ;
MINUS     : '-' ;
TIMES     : '*' ;
DIV       : '/' ;

ASSIGN    : ':=' ;

GEQ       : '>=' ;
LEQ       : '<=' ;
NEQ       : '<>' ;
GT        : '>'  ;
LT        : '<'  ;
EQ        : '='  ;
LBRACE    : '{'  ;
RBRACE    : '}'  ;
LBRACKET  : '['  ;
RBRACKET  : ']'  ;
LPAREN    : '('  ;
RPAREN    : ')'  ;
COMMA     : ','  ;
SEMICOLON : ';'  ;
DOTDOT    : '..' ;

WS : [ \t\r\n]+ -> skip ;

ERROR_TOKEN : . ;

