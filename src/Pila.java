import java.util.Stack;

public class Pila {
    public Stack<Elemento> pila;

    public Pila(){
        pila = new Stack<>();
    }

    public void push(Elemento e){
        pila.push(e);
    }

    public Elemento pop(){
        if (!pila.isEmpty()) {
            return pila.pop();
        } else{
            return null;
        }
    }

    public boolean isEmpty(){
        return pila.isEmpty();
    }

    @Override
    public String toString() {
        String texto = "Contenido de la pila:\n";

        for (Elemento e : pila) {
            texto += e.toString() + "\n";
        }

        return texto;
    }
}
