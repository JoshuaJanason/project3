package simplf;

import javax.management.RuntimeErrorException;

class Environment {
        //throw new UnsupportedOperationException("TODO: implement environments.");
        private Environment enclosing; //for outer scope
        private AssocList head; //head of linkd list
        Environment() //const.
        { 
            this(null); 
        }
    

    Environment(Environment out) { //const for ll
        this.enclosing = out;
        this.head = null;
        //throw new UnsupportedOperationException("TODO: implement environments.");
    }

    void define(Token varToken, String name, Object value) {
        head= new AssocList(name, value,head); //create head from assoclist with name, val, and head para
        //throw new UnsupportedOperationException("TODO: implement environments.");
    }

    void assign(Token name, Object value) { //assign the variable 
        String key = name.lexeme;
        for(AssocList p = head; p!=null; p =p.next) //go through linked list
        {
            if(p.name.equals(key)) //POINTER p
            {
                p.value=value; //UPDATE the p value
                return;
            }
        }
        if(enclosing!=null) //if not in scope
        {
            enclosing.assign(name,value);
            return;
        }
        throw new RuntimeException("error undefined");
        //throw new UnsupportedOperationException("TODO: implement environments.");
    }

    Object get(Token name) { //get the variable
        String key = name.lexeme;
        for(AssocList p = head; p != null;p=p.next)
        {
            if(p.name.equals(key))
            return p.value;
        }
        if(enclosing!= null) return enclosing.get(name);
        throw new RuntimeException("error undefined");
        //throw new UnsupportedOperationException("TODO: implement environments.");
    }
}

