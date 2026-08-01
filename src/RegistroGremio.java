import java.util.Scanner;

public class RegistroGremio {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos miembros tiene el gremio? ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        Personaje[] equipo = new Personaje[cantidad];

        for (int i = 0; i < equipo.length; i++) {

            equipo[i] = new Personaje();

            System.out.println("\nMiembro " + (i + 1));

            System.out.print("Nombre: ");
            equipo[i].nombre = sc.nextLine();

            System.out.print("Clase: ");
            equipo[i].clase = sc.nextLine();

            System.out.print("Nivel: ");
            equipo[i].nivel = sc.nextInt();

            System.out.print("Vida: ");
            equipo[i].vida = sc.nextInt();

            System.out.print("Vida máxima: ");
            equipo[i].vidaMaxima = sc.nextInt();

            System.out.print("Ataque: ");
            equipo[i].ataque = sc.nextInt();

            System.out.print("Defensa: ");
            equipo[i].defensa = sc.nextInt();

            System.out.print("Oro: ");
            equipo[i].oro = sc.nextDouble();

            equipo[i].estaVivo = true;

            sc.nextLine();
        }

        System.out.println("\n===== GREMIO =====");

        for (int i = 0; i < equipo.length; i++) {

            System.out.println("---------------------------");
            System.out.println("Nombre: " + equipo[i].nombre);
            System.out.println("Clase: " + equipo[i].clase);
            System.out.println("Nivel: " + equipo[i].nivel);
            System.out.println("Vida: " + equipo[i].vida);
            System.out.println("Ataque: " + equipo[i].ataque);
            System.out.println("Defensa: " + equipo[i].defensa);
            System.out.println("Oro: " + equipo[i].oro);

        }

        if (equipo.length > 0) {

            double totalOro = 0;
            int sumaNivel = 0;

            int posMayor = 0;
            int posMenor = 0;

            for (int i = 0; i < equipo.length; i++) {

                totalOro += equipo[i].oro;
                sumaNivel += equipo[i].nivel;

                if (equipo[i].vida > equipo[posMayor].vida) {
                    posMayor = i;
                }

                if (equipo[i].vida < equipo[posMenor].vida) {
                    posMenor = i;
                }

            }

            double promedioOro = totalOro / equipo.length;
            double promedioNivel = (double) sumaNivel / equipo.length;

            int superiores = 0;

            for (int i = 0; i < equipo.length; i++) {

                if (equipo[i].nivel > promedioNivel) {
                    superiores++;
                }

            }

            System.out.println("\nOro total: " + totalOro);
            System.out.println("Promedio de oro: " + promedioOro);

            System.out.println("Más vida: " + equipo[posMayor].nombre + " (" + equipo[posMayor].vida + ")");
            System.out.println("Menos vida: " + equipo[posMenor].nombre + " (" + equipo[posMenor].vida + ")");

            System.out.println("Miembros sobre el nivel promedio: " + superiores);

        }

        System.out.print("\nBuscar miembro por nombre: ");
        String buscar = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < equipo.length; i++) {

            if (equipo[i].nombre.equalsIgnoreCase(buscar)) {

                encontrado = true;

                System.out.println("\n===== FICHA =====");
                System.out.println("Nombre: " + equipo[i].nombre);
                System.out.println("Clase: " + equipo[i].clase);
                System.out.println("Nivel: " + equipo[i].nivel);
                System.out.println("Vida: " + equipo[i].vida);
                System.out.println("Ataque: " + equipo[i].ataque);
                System.out.println("Defensa: " + equipo[i].defensa);
                System.out.println("Oro: " + equipo[i].oro);

            }

        }

        if (!encontrado) {
            System.out.println("El miembro no pertenece al gremio.");
        }

        int beneficiados = 0;

        for (int i = 0; i < equipo.length; i++) {

            if (equipo[i].nivel < 5) {

                equipo[i].oro += 50;
                beneficiados++;

            }

        }

        System.out.println("\nMiembros que recibieron subsidio: " + beneficiados);

        for (int i = 0; i < equipo.length; i++) {

            int siguiente = (i + 1) % equipo.length;

            int danio = equipo[i].ataque - equipo[siguiente].defensa;

            if (danio < 0) {
                danio = 0;
            }

            equipo[siguiente].vida -= danio;

            if (equipo[siguiente].vida < 0) {
                equipo[siguiente].vida = 0;
                equipo[siguiente].estaVivo = false;
            }

        }

        System.out.println("\n===== ESTADO FINAL =====");

        for (int i = 0; i < equipo.length; i++) {

            System.out.println(
                    equipo[i].nombre +
                            " - Vida: " + equipo[i].vida +
                            " - Vivo: " + equipo[i].estaVivo);

        }

        sc.close();

    }

}