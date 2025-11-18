//Asignacion de Prioridad en las tareas
package Sistema_Gestion;

/**
 *
 * @author yedel
 */
public enum Prioridad {
    BAJA, MEDIA, ALTA;

    public static Prioridad parserString (String s) {
        if (s == null) return null;
        s = s.trim().toLowerCase();
        switch (s) {
            case "1":
            case "baja":
            case "low":
                return BAJA;
            case "2":
            case "media":
            case "medium":
                return MEDIA;
            case "3":
            case "alta":
            case "high":
                return ALTA;
            default:
                return null;
        }
    }

    @Override
    public String toString() {
       switch (this){
           case BAJA: return "Baja";
           case MEDIA: return "Media";
           case ALTA: return "Alta";
           default: return super.toString();
           
       }
           
     }

}
