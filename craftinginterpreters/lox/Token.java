package com.craftinginterpreters.lox;

public class Token {
    final TokenType type;
    final String lexeme;
    final Object literal;
    final int line;
    Token(TokenType type,String lexeme,Object literal,int line){
        this.type = type;
        this.lexeme = lexeme;
        this.literal = literal;
        this.line = line;
    }
    public String toString(){
        return type+ " " + lexeme + " " +literal;
    }

    enum TokenType{
        LEFT_PAREN,BREAK,RIGHT_PAREN,LEFT_BRACE,RIGHT_BRACE,
        COMMA,DOT,MINUS,PLUS,SEMICOLON,SLASH,STAR,
        BANG,BANG_EQUAL,
        EQUAL,EQUAL_EQUAL,
        GREATER,GREATER_EQUAL,
        LESS,LESS_EQUAL,

        IDENTIFIER,STRING,NUMBER,

        AND,CLASS,ELSE,FALSE,FUN,FOR,IF,NIL,OR,PRINT,RETURN,SUPER,HITS,THIS,TRUE,VAR,WHILE,

        EOF
    }
}
