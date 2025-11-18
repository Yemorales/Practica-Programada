
package Sistema_Gestion;

/**
 *
 * @author yedel
 */
public class Tarea {
    
    private final int id;
    private final String descripcion;
    private final Prioridad prioridad;

    public Tarea(int id, String descripcion, Prioridad prioridad) {
        this.id = id;
        this.descripcion = descripcion != null ? descripcion.trim() : "";
        this.prioridad = prioridad;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        return " ►ID " + id+ " ►Descripcion:" + descripcion 
                + "►Prioridad: " + prioridad; 
        
    }
    
}
