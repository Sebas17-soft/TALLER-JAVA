import java.util.Scanner;

public class BitacoraMazmorra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] oro = new int[7];
        int total = 0;
        int salasVacias = 0;

        // Pedir el oro de cada sala
        for (int i = 0; i < oro.length; i++) {
            System.out.print("Ingrese el oro de la sala " + (i + 1) + ": ");
            oro[i] = sc.nextInt();
        }

        System.out.println("\n===== BITÁCORA DE LA MAZMORRA =====");

        // Mostrar la bitácora y calcular el total
        for (int i = 0; i < oro.length; i++) {
            System.out.println("Sala " + (i + 1) + ": " + oro[i] + " de oro");
            total += oro[i];

            if (oro[i] == 0) {
                salasVacias++;
            }
        }

        System.out.println("\nOro total encontrado: " + total);

        // Consultar una sala
        System.out.print("\nIngrese el número de una sala (1 a 7): ");
        int sala = sc.nextInt();

        if (sala >= 1 && sala <= 7) {
            System.out.println("En la sala " + sala + " había " + oro[sala - 1] + " de oro.");
        } else {
            System.out.println("Número de sala no válido.");
        }

        System.out.println("Salas vacías: " + salasVacias);

        // BONUS
        System.out.println("\n===== GRÁFICO =====");

        for (int i = 0; i < oro.length; i++) {

            System.out.print("Sala " + (i + 1) + " | ");

            for (int j = 0; j < oro[i] / 10; j++) {
                System.out.print("#");
            }

            System.out.println();
        }

        sc.close();
    }
}
