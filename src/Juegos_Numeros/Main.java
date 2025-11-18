//Desarrolla un programa en Java que utilice un método recursivo para calcular la suma de los
//dígitos de un número entero positivo ingresado por el usuario.

package Juegos_Numeros;
import javax.swing.JOptionPane;
/**
 *
 * @author yedelyn
 */
public class Main {
// Metodo recursivo que suma los dígitos de n (n >= 0)
    public static int sumaDigitos(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumaDigitos(n / 10);
    }

    public static void main(String[] args) {
        
        while (true) {
            String entrada = JOptionPane.showInputDialog(
                null,
                "Ingrese un número entero positivo de mas de 2 digitos :",
                "Suma de dígitos",
                JOptionPane.QUESTION_MESSAGE
            );

            // Si el usuario cancela o cierra el diálogo, salir
            if (entrada == null) {
                JOptionPane.showMessageDialog(
                    null,
                    "Operación cancelada.",
                    "Suma de dígitos",
                    JOptionPane.INFORMATION_MESSAGE
                );
                System.exit(0);
            }

            entrada = entrada.trim();
            if (entrada.isEmpty()) {
                JOptionPane.showMessageDialog(
                    null,
                    "Entrada vacía. Intente de nuevo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            int numero;
            try {
                numero = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Error: \"" + entrada + "\" no es un número entero válido. Intente de nuevo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            if (numero < 0) {
                JOptionPane.showMessageDialog(
                    null,
                    "Error: se ingresó un número negativo. Por favor ingrese un número entero positivo.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                continue;
            }

            int suma = sumaDigitos(numero);
            JOptionPane.showMessageDialog(
                null,
                "Número ingresado: " + numero + "\nSuma de sus dígitos: " + suma,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
            );
            System.exit(0);
        }
    }
    
}
