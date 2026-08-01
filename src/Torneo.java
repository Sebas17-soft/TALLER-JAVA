import java.util.Scanner;

public class Torneo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vida = 100;
        int oro = 0;
        int peleasGanadas = 0;
        int opcion;

        do {

            System.out.println("\n===== TORNEO =====");
            System.out.println("1. Pelear");
            System.out.println("2. Descansar");
            System.out.println("3. Ver estado");
            System.out.println("4. Retirarse");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    vida -= 15;
                    oro += 40;
                    peleasGanadas++;

                    System.out.println("Ganaste la pelea.");
                    System.out.println("Vida: " + vida);
                    System.out.println("Oro: " + oro);

                    // BONUS
                    if (peleasGanadas % 3 == 0 && vida > 0) {
                        System.out.println("¡¡Apareció un JEFE!!");
                        vida -= 40;
                        oro += 150;
                        System.out.println("Derrotaste al jefe.");
                        System.out.println("Vida: " + vida);
                        System.out.println("Oro: " + oro);
                    }

                    break;

                case 2:

                    if (oro >= 10) {
                        oro -= 10;
                        vida += 20;

                        if (vida > 100) {
                            vida = 100;
                        }

                        System.out.println("Has descansado.");
                    } else {
                        System.out.println("No tienes suficiente oro para descansar.");
                    }

                    break;

                case 3:

                    System.out.println("===== ESTADO =====");
                    System.out.println("Vida: " + vida);
                    System.out.println("Oro: " + oro);
                    System.out.println("Peleas ganadas: " + peleasGanadas);

                    break;

                case 4:

                    System.out.println("Te has retirado del torneo.");
                    break;

                default:

                    System.out.println("Opción no válida.");
            }

            if (vida <= 0) {
                System.out.println("Has sido eliminado del torneo.");
            }

        } while (opcion != 4 && vida > 0);

        System.out.println("\n===== RESUMEN =====");
        System.out.println("Peleas ganadas: " + peleasGanadas);
        System.out.println("Oro final: " + oro);
        System.out.println("Vida final: " + vida);

        sc.close();
    }
}
