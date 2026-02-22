package com.craftinginterpreters.lox;
import java.util.HashMap;
import java.util.Map;
public class Environment {
    final Environment enclosing;
    private final Map<String,Object> values = new HashMap<>();

    Environment() {
        enclosing = null;
    }
    Environment(Environment enclosing) {
        this.enclosing = enclosing;
    }

    void define(String name, Object value) {
        values.put(name, value);
    }

    Object get(Token name){
        if(values.containsKey(name.lexeme)){
            if(values.get(name.lexeme) == null){
                throw new RuntimeError(name,"the variable "+name.lexeme+" has no defined value");
            }
            return values.get(name.lexeme); //Return value from current environment
        }
        if (enclosing != null) return enclosing.get(name); //Only search enclosing if not found locally

        throw new RuntimeError(name,
                "Undefined variable '" + name.lexeme + "'.");
    }

    void assign(Token name, Object value) {
        if (values.containsKey(name.lexeme)) {
            values.put(name.lexeme, value);
            return;
        }
        if (enclosing != null) {
            enclosing.assign(name, value);
            return;
        }
        throw new RuntimeError(name,
                "Undefined variable '" + name.lexeme + "'.");
    }


}
