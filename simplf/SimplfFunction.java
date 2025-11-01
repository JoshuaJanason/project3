package simplf;

import java.util.List;

class SimplfFunction implements SimplfCallable {
    private final Stmt.Function declaration;   // fun name(params) { body }
    private final Environment closure;         // env captured at definition

    SimplfFunction(Stmt.Function declaration, Environment closure) {
        this.declaration = declaration;
        this.closure = closure;
    }

    // If your SimplfCallable includes arity(), keep this. If not, delete it.
    @Override
    public int arity() {
        return declaration.params.size();  // assumes List<Token>
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> args) {
        Environment callEnv = new Environment(closure);

        // Bind parameters
        for(int i = 0; i < declaration.params.size(); i++) 
        {
            Token paramTok = declaration.params.get(i);
            //String name = declaration.params.get(i).lexeme; // adjust if param type differs
            String name = paramTok.lexeme;  
            callEnv.define(paramTok, name, args.get(i));
        }

        try {
            // Use ONE of these depending on your AST:
            Object result = interpreter.executeBlock(declaration.body, callEnv); // if body is List<Stmt>
            return result;                
            // interpreter.executeBlock(declaration.body.statements, callEnv);  // if body is a Block node
        } catch (Return r) {
            return r.value;
        }
        //return null; // default “nil”
    }

    @Override
    public String toString() {
        String nm = (declaration.name != null) ? declaration.name.lexeme : "";
        return nm.isEmpty() ? "<fn>" : "<fn " + nm + ">";
    }
}