public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca un número positivo: ");
        int num = Integer.parseInt(System.console().readLine());
        int suma = 0;

        if (num < 0) {
            System.out.println("No se puede calcular");
        } else {
            for (int i = 1; i <= 100; i++) {
                suma += num + i;
            }
        }
        System.out.printf("La suma de los 100 numeros siguientes a %d es %d", num, suma);
    }
}
