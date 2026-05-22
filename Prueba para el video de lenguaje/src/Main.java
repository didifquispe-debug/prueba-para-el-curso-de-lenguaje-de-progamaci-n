import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("=== Calculadora Básica ===\n");

        while (continuar) {
            try {
                // Solicitar primer número
                System.out.print("Ingresa el primer número: ");
                double num1 = scanner.nextDouble();

                // Solicitar operación
                System.out.print("Ingresa la operación (+, -, *, /): ");
                char operacion = scanner.next().charAt(0);

                // Solicitar segundo número
                System.out.print("Ingresa el segundo número: ");
                double num2 = scanner.nextDouble();

                // Realizar cálculo
                double resultado = 0;
                boolean operacionValida = true;

                switch (operacion) {
                    case '+':
                        resultado = num1 + num2;
                        break;
                    case '-':
                        resultado = num1 - num2;
                        break;
                    case '*':
                        resultado = num1 * num2;
                        break;
                    case '/':
                        if (num2 == 0) {
                            System.out.println("Error: No se puede dividir entre cero.\n");
                            operacionValida = false;
                        } else {
                            resultado = num1 / num2;
                        }
                        break;
                    default:
                        System.out.println("Operación no válida.\n");
                        operacionValida = false;
                }

                if (operacionValida) {
                    System.out.println("Resultado: " + num1 + " " + operacion + " " + num2 + " = " + resultado + "\n");
                }

                // Preguntar si continuar
                System.out.print("¿Deseas hacer otra operación? (s/n): ");
                char respuesta = scanner.next().charAt(0);
                if (respuesta != 's' && respuesta != 'S') {
                    continuar = false;
                }
                System.out.println();

            } catch (Exception e) {
                System.out.println("Error: Ingresa valores válidos.\n");
                scanner.nextLine(); // Limpiar el buffer
            }
        }

        System.out.println("Gracias por usar la calculadora. ¡Hasta luego!");
        scanner.close();
    }
}