package com.craftinginterpreters.lox;
import java.util.List;

class LoxFunction implements LoxCallable {
    private final Object declaration;  // Can be Stmt.Function or Expr.Lambda
    private final Environment closure;

    // Single constructor that accepts either a Stmt.Function or Expr.Lambda
    LoxFunction(Object declaration, Environment closure) {
        // Sanity check: ensure it's one of the allowed types
        if (!(declaration instanceof Stmt.Function || declaration instanceof Expr.Lambda)) {
            throw new RuntimeException("Invalid function node: " + declaration);
        }
        this.declaration = declaration;
        this.closure = closure;
    }

    @Override
    public int arity() {
        if (declaration instanceof Stmt.Function) {
            return ((Stmt.Function) declaration).params.size();
        } else {
            return ((Expr.Lambda) declaration).params.size();
        }
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> arguments) {
        Environment environment = new Environment(closure);

        // Bind parameters
        if (declaration instanceof Stmt.Function) {
            Stmt.Function func = (Stmt.Function) declaration;
            for (int i = 0; i < func.params.size(); i++) {
                environment.define(func.params.get(i).lexeme, arguments.get(i));
            }
            // Execute body
            try {
                interpreter.executeBlock(func.body, environment);
            } catch (Return returnValue) {
                return returnValue.value;
            }
        } else {
            Expr.Lambda lambda = (Expr.Lambda) declaration;
            for (int i = 0; i < lambda.params.size(); i++) {
                environment.define(lambda.params.get(i).lexeme, arguments.get(i));
            }
            try {
                interpreter.executeBlock(lambda.body, environment);
            } catch (Return returnValue) {
                return returnValue.value;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        if (declaration instanceof Stmt.Function) {
            return "<fn " + ((Stmt.Function) declaration).name.lexeme + ">";
        } else {
            return "<fn lambda>";
        }
    }
}