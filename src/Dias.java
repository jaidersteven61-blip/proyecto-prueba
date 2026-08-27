import java.util.Scanner;
public class Dias {
    public static void main(String[] args) {
/*
        int dia = scanner.nextInt();
        String nombreDia;
        Scanner scanner = new Scanner(System.in);

        switch (dia) {
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miércoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            case 6:
                nombreDia = "Sábado";
                break;
            case 7:
                nombreDia = "Domingo";
                break;
            default:
                nombreDia = "Día inválido";
                break;
        }

        System.out.println("El día correspondiente es: " + nombreDia);
        scanner.close();
*/

        Scanner scanner = new Scanner(System.in);

        System.out.println("Numero 1");
        double a = scanner.nextDouble();

        System.out.println("Operacion (+, -, *, /):");
        char operacion = scanner.next().charAt(0);

        System.out.println("Numero 2");
        double b = scanner.nextDouble();

        double resultado;
        switch (operacion) {
            case '+':
                resultado = a + b;
                break;
            case '-':
                resultado = a - b;
                break;
            case '*':
                resultado = a * b;
                break;
            case '/':
                if (b != 0) {
                    resultado = a / b;
                } else {
                    System.out.println("Error: División por cero");
                    scanner.close();
                    return;
                }
                break;
            default:
                System.out.println("Operación inválida");
                scanner.close();
                return;
        }

        System.out.println("El resultado es: " + resultado);
        scanner.close();

    }
}
