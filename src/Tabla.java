public class Tabla {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿De que numero quiere la tabla?: ");
        int numero = sc.nextInt();

        System.out.println("\ntabla del " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();

}
}