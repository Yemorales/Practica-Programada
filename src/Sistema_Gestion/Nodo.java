// Clase Nodo


package Sistema_Gestion;

/**
 *
 * @author yedel
 */
public class Nodo {
    public Tarea tarea;
    public Nodo siguiente;

    public Nodo(Tarea tarea) {
        this.tarea = tarea;
        this.siguiente = null;
    }
    
    
}
