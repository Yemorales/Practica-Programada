
//Implementar un sistema de gestión de tareas de mantenimiento utilizando una
//estructura de datos tipo cola. El sistema debe permitir gestionar y procesar tareas de
//mantenimiento de manera que se priorice la primera tarea ingresada para su ejecución,
//y debe incluir funcionalidades adicionales para mejorar la experiencia del usuario.


package Sistema_Gestion;
import javax.swing.JOptionPane;

/**
 *
 * @author yedelyn
 */
public class Main {
    
    private static final Cola cola = new Cola();
    
    public static void main(String[] args) {
        // Menu
        
        JOptionPane.showMessageDialog(null, "=== Sistema de Gestión de Tareas de Mantenimiento ===", "Inicio", JOptionPane.INFORMATION_MESSAGE);
        boolean ejecutando = true;
        while (ejecutando) {
            String opcion = JOptionPane.showInputDialog(
                null,
                "Menú de opciones:\n" +
                "1. Insertar una nueva tarea.\n" +
                "2. Completar la tarea más antigua.\n" +
                "3. Mostrar todas las tareas en la cola.\n" +
                "4. Buscar una tarea por ID.\n" +
                "5. Contar el total de tareas pendientes.\n" +
                "6. Salir del sistema.\n\n" +
                "Ingresa el número de la opción (1-6):",
                "Menú",
                JOptionPane.QUESTION_MESSAGE
            );

            if (opcion == null) { // usuario cerró o canceló
                break;
            }

            opcion = opcion.trim();
            switch (opcion) {
                case "1":
                    insertarTarea();
                    break;
                case "2":
                    completarTarea();
                    break;
                case "3":
                    mostrarTodas();
                    break;
                case "4":
                    buscarPorId();
                    break;
                case "5":
                    contarTareas();
                    break;
                case "6":
                    ejecutando = false;
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema. ¡Hasta luego!", "Salir", JOptionPane.INFORMATION_MESSAGE);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Ingresa un número entre 1 y 6.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        }
        System.exit(0);
    }

    private static void insertarTarea() {
        String nombre = JOptionPane.showInputDialog(null, "Nombre de la tarea:", "Insertar Tarea", JOptionPane.QUESTION_MESSAGE);
        if (nombre == null) return; // cancelado
        nombre = nombre.trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío. Operación cancelada.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Prioridad prioridad = null;
        while (prioridad == null) {
            String pInput = JOptionPane.showInputDialog(
                null,
                "Selecciona prioridad:\n1) Baja\n2) Media\n3) Alta\n\nIngresa 1-3 o el nombre de la prioridad:",
                "Prioridad",
                JOptionPane.QUESTION_MESSAGE
            );
            if (pInput == null) return; // cancelado
            prioridad = Prioridad.parserString(pInput);
            if (prioridad == null) {
                JOptionPane.showMessageDialog(null, "Prioridad no válida. Intenta nuevamente.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        }

        Tarea t = cola.encolar(nombre, prioridad);
        JOptionPane.showMessageDialog(null, "Tarea insertada:\n" + t, "Insertada", JOptionPane.INFORMATION_MESSAGE);

        // Además imprimimos en la consola la información de la tarea (incluido el nombre)
        System.out.println("Tarea insertada en la cola:");
        System.out.println("ID: " + t.getId());
        System.out.println("Nombre: " + t.getDescripcion());
        System.out.println("Prioridad: " + t.getPrioridad());
        System.out.println("-----------------------------------");
    }

    private static void completarTarea() {
        if (cola.estaVacia()) {
            JOptionPane.showMessageDialog(null, "No hay tareas pendientes para completar.", "Información", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("No hay tareas pendientes para completar.");
            return;
        }
        Tarea completada = cola.desencolar();
        JOptionPane.showMessageDialog(null, "Tarea completada y eliminada de la cola:\n" + completada, "Completada", JOptionPane.INFORMATION_MESSAGE);

        // Imprimir en consola la información de la tarea completada (incluido el nombre)
        System.out.println("Tarea completada y removida de la cola:");
        System.out.println("ID: " + completada.getId());
        System.out.println("Nombre: " + completada.getDescripcion());
        System.out.println("Prioridad: " + completada.getPrioridad());
        System.out.println("-----------------------------------");
    }

    private static void mostrarTodas() {
        if (cola.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La cola está vacía. No hay tareas pendientes.", "Información", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("La cola está vacía. No hay tareas pendientes.");
            return;
        }
        Tarea[] tareas = cola.listarTareas();
        StringBuilder sb = new StringBuilder();
        sb.append("Tareas en la cola:\n\n");
        for (int i = 0; i < tareas.length; i++) {
            sb.append(tareas[i].toString());
            if (i < tareas.length - 1) sb.append("\n");
        }
        sb.append("\n\nTotal de tareas pendientes: ").append(cola.contar());
        JOptionPane.showMessageDialog(null, sb.toString(), "Listado de Tareas", JOptionPane.INFORMATION_MESSAGE);

        // Imprimir en consola las informaciones (incluido el nombre) de cada tarea
        System.out.println("Listado de tareas en la cola:");
        for (int i = 0; i < tareas.length; i++) {
            Tarea t = tareas[i];
            System.out.println("ID: " + t.getId() + " | Nombre: " + t.getDescripcion()+ " | Prioridad: " + t.getPrioridad());
        }
        System.out.println("Total de tareas pendientes: " + cola.contar());
        System.out.println("-----------------------------------");
    }

    private static void buscarPorId() {
        String s = JOptionPane.showInputDialog(null, "Ingresa el ID de la tarea a buscar:", "Buscar por ID", JOptionPane.QUESTION_MESSAGE);
        if (s == null) return; // cancelado
        s = s.trim();
        int id;
        try {
            id = Integer.parseInt(s);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID inválido. Debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Tarea encontrada = cola.buscarPorId(id);
        if (encontrada == null) {
            JOptionPane.showMessageDialog(null, "No se encontró ninguna tarea con ID " + id + ".", "No encontrada", JOptionPane.INFORMATION_MESSAGE);
            System.out.println("Búsqueda por ID: No se encontró tarea con ID " + id + ".");
        } else {
            JOptionPane.showMessageDialog(null, "Tarea encontrada:\n" + encontrada, "Encontrada", JOptionPane.INFORMATION_MESSAGE);
            // Imprimir en consola la información de la tarea encontrada
            System.out.println("Tarea encontrada:");
            System.out.println("ID: " + encontrada.getId());
            System.out.println("Nombre: " + encontrada.getDescripcion());
            System.out.println("Prioridad: " + encontrada.getPrioridad());
            System.out.println("-----------------------------------");
        }
    }

    private static void contarTareas() {
        JOptionPane.showMessageDialog(null, "Total de tareas pendientes: " + cola.contar(), "Conteo", JOptionPane.INFORMATION_MESSAGE);
        System.out.println("Total de tareas pendientes: " + cola.contar());
        System.out.println("-----------------------------------");
    }
    
}
