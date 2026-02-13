import java.util.Scanner;

public class App {
    
    public static void verificarNumero(int numero) throws NumeroImparException {
        if (numero % 2 != 0) {
            throw new NumeroImparException("Error: El número " + numero + " es impar");
        } else {
            System.out.println("El número " + numero + " es par. Todo correcto.");
        }
    }
    
    static class NumeroImparException extends Exception {
        public NumeroImparException(String mensaje) {
            super(mensaje);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- VERIFICADOR DE NÚMEROS PARES ---");
        System.out.println("Ingresa un número y te diré si es par o impar");
        System.out.println("(Si es impar, lanzará una excepción)");
        
        try {
            System.out.print("\nIngresa un número entero: ");
            int numero = scanner.nextInt();
            
            verificarNumero(numero);

        } catch (NumeroImparException e) {
            System.out.println("EXCEPCIÓN CAPTURADA: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Debes ingresar un número entero válido");
        } finally {
            scanner.close();
        }
        System.out.println("\nPrograma finalizado.");
    }
}