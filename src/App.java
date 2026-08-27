import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        /*
        System.out.println("Hello, World!");

        // operadores aritméticos
        int a = 10; int b = 3;
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));

        // para division real, uno de los operandos debe ser double
        System.out.print(10.0 / 3.0); // 3.3333333333333335

        // operadores de asignación abreviados
        int x = 10;
        x += 5; // x = x + 5 = 15
        x -= 3; // x = x - 3 = 12
        x *= 2; // x = x * 2 = 24
        x /= 4; // x = x / 4 = 6
        x++; // x = x + 1 = 7
        x--; // x = x - 1 = 6
        System.out.println("Valor final de x: " + x); // 6

        // operadores de comparación
        int edad = 20;

        System.out.println(edad == 20); // true - igual a
        System.out.println(edad != 18); // true - diferente de
        System.out.println(edad > 18); // true - mayor que
        System.out.println(edad < 18); // true - menor que
        System.out.println(edad >= 20); // true - mayor o igual que
        System.out.println(edad <= 19); // true - menor o igual que

        boolean mayorDeEdad = true;
        boolean tieneCarnet = false;

        System.out.println(mayorDeEdad && tieneCarnet); // false - ambos deben ser true
        System.out.println(mayorDeEdad || tieneCarnet); // true - al menos uno debe ser true
        System.out.println(!mayorDeEdad); // false - niega el valor de la variable

*/
/*
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿como te llamas? ");
        String nombre = scanner.nextLine();

        System.out.print("cuantos años tienes? ");
        int edad = scanner.nextInt();

        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");

        scanner.close();
*/

// paso 1 declarar variables EJERCICIO DE PUNTOS

/*
        double base;
        double altura;

        // paso 2: calcular
        System.out.print("Ingrese la base del triángulo: ");
        Scanner scanner = new Scanner(System.in);
        base = scanner.nextDouble();


        System.out.print("Ingrese la altura del triángulo: ");
        altura = scanner.nextDouble();

        double area = (base * altura) / 2;
        System.out.println("El área del triángulo es: " + area);

        scanner.close();


    Public class Promedio {
            public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                System.out.print("Nota 1: ");
                double nota1 = scanner.nextDouble();

                System.out.print("Nota 2: ");
                double nota2 = scanner.nextDouble();

                System.out.print("Nota 3: ");
                double nota3 = scanner.nextDouble();

                double promedio = (nota1 + nota2 + nota3) / 3;
                System.out.println("El promedio de las notas es: " + promedio);

                scanner.close();
            }
        }
    int nota = 75;

    if (nota >= 90) {
        System.out.println("Excelente");
    } else if (nota >= 80) {
        System.out.println("Bueno");
    } else if (nota >= 70) {
        System.out.println("Aprobado");
    } else {
        System.out.println("Reprobado");
    }

    // operador ternario
    String mensaje = (edad >= 18) ? "Eres mayor de edad" : "Eres menor de edad";
    System.out.println(mensaje);
*/

int dia = 3;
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

scanner.close();
}
}
}

// esto es un comentario