/*
package com.craftinginterpreters.lox;
import com.craftinginterpreters.lox.Token;
import com.craftinginterpreters.lox.Token.TokenType;
class AstPrinter implements Expr.Visitor<String> {
    String print(Expr expr) {
        return expr.accept(this);
    }

    @Override
    public String visitBinaryExpr(Expr.Binary expr) {
        return parenthesize(expr.operator.lexeme, expr.left, expr.right);
    }

    @Override
    public String visitGroupingExpr(Expr.Grouping expr) {
        return parenthesize("group", expr.expression);
    }

    @Override
    public String visitLiteralExpr(Expr.Literal expr) {
        if (expr.value == null) return "nil";
        return expr.value.toString();
    }

    @Override
    public String visitUnaryExpr(Expr.Unary expr) {
        return parenthesize(expr.operator.lexeme, expr.right);
    }

//    @Override
//    public String visitRPNExpr(Expr.RPN expr) {
//        String left= expr.left.accept(this);
//        String right = expr.right.accept(this);
//        String operator =expr.right.toString();
//        return left +" " + right +" "+expr.operator.lexeme;
//    }
    // In AstPrinter - add this method:
    public String toRPN(Expr expr) {
        if (expr instanceof Expr.Binary) {
            Expr.Binary binary = (Expr.Binary) expr;
            String left = toRPN(binary.left);
            String right = toRPN(binary.right);
            return left + " " + right + " " + binary.operator.lexeme;
        } else if (expr instanceof Expr.Literal) {
            return ((Expr.Literal) expr).value.toString();
        } else if (expr instanceof Expr.Grouping) {
            return toRPN(((Expr.Grouping) expr).expression);
        }
        return "";
    }


    private String parenthesize(String name, Expr... exprs) {
        StringBuilder builder = new StringBuilder();
        builder.append("(").append(name);
        for (Expr expr : exprs) {
            builder.append(" ");
            builder.append(expr.accept(this));
        }
        builder.append(")");
        return builder.toString();
    }




}
*/
