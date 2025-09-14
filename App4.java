import java.util.Deque;
import java.util.ArrayDeque;

class Accions {
    int id;
    String accion;

    public Accions(int id, String accion) {
    this.id = id;
    this.accion = accion;  
    }

    @Override
    public String toString(){
        return "ID: " + id + ", Accion: "  + accion;
    }
}

public class App4{
    public static void main (String[] args){
        Deque<Accions> stack = new ArrayDeque<>();
        stack.push(new Accions(1, "Escribir título"));
        stack.push(new Accions(2, "Escribir párrafo"));
        stack.push(new Accions(3, "Borrar párrafo"));
        for (Accions texto : stack){
            System.out.println(texto);
        }
        stack.pop();
        System.out.println(stack);
        Accions desharia = stack.peek();
        System.out.println("--------------------------------------------------");
        System.out.println("Próximo a eliminar: " + desharia);
        System.out.println("--------------------------------------------------");
        System.out.println("Acciones que quedan en la pila:");
        System.out.println(stack);
    }
}
    