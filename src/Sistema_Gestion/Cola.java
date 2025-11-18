
// Clase para imprementacion de cola

package Sistema_Gestion;

/**
 *
 * @author yedelyn
 */
public class Cola {
    
    private Nodo inicio; // inicio de la cola 
    private Nodo fin;   // final de la cola 
    private int size; // tamano
    private int siguienteId; // genera IDs

    public Cola() {
        this.inicio = null;
        this.fin = null;
        this.size = 0;
        this.siguienteId = 1;
    }
    
    // Inserta nueva tarea a la cola
    public Tarea encolar(String descripcion, Prioridad prioridad) {
        Tarea t = new Tarea(siguienteId++, descripcion, prioridad);
        Nodo n = new Nodo(t);
        if (fin == null) {
            // cola vacía
            inicio = fin = n;
        } else {
            fin.siguiente = n;
            fin = n;
        }
        size++;
        return t;
    }
    //Elimina la tarea en cola
    public Tarea desencolar() {
        if (inicio == null) return null;
        Tarea t = inicio.tarea;
        inicio = inicio.siguiente;
        if (inicio == null) fin = null;
        size--;
        return t;
    }
    // Muestra un arreglo con las tareas en Orden FIFO
    public Tarea[] listarTareas() {
        Tarea[] arr = new Tarea[size];
        Nodo cur = inicio;
        int i = 0;
        while (cur != null) {
            arr[i++] = cur.tarea;
            cur = cur.siguiente;
        }
        return arr;
    }
    // Busca la tarea por ID
    public Tarea buscarPorId(int id) {
        Nodo cur = inicio;
        while (cur != null) {
            if (cur.tarea.getId() == id) return cur.tarea;
            cur = cur.siguiente;
        }
        return null;
    }
    // Cuenta el numero de tareas pendientes
    public int contar() {
        return size;
    }

    public boolean estaVacia() {
        return size == 0;
    }
    
    
}
