import java.util.Scanner;

public class Aventura {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Personaje 1
        Personaje p1 = new Personaje();

        p1.nombre = "Arthas";
        p1.clase = "Guerrero";
        p1.nivel = 10;
        p1.vida = 120;
        p1.vidaMaxima = 120;
        p1.ataque = 30;
        p1.defensa = 15;
        p1.oro = 250;
        p1.estaVivo = true;
        p1.arma = "Espada";
        p1.esVenenoso = false;

        // Personaje 2
        Personaje p2 = new Personaje();

        p2.nombre = "Lyra";
        p2.clase = "Arquera";
        p2.nivel = 8;
        p2.vida = 90;
        p2.vidaMaxima = 90;
        p2.ataque = 24;
        p2.defensa = 10;
        p2.oro = 180;
        p2.estaVivo = true;
        p2.arma = "Arco";
        p2.esVenenoso = false;

        // Personaje 3
        Personaje p3 = new Personaje();

        System.out.print("Nombre: ");
        p3.nombre = sc.nextLine();

        System.out.print("Clase: ");
        p3.clase = sc.nextLine();

        System.out.print("Nivel: ");
        p3.nivel = sc.nextInt();

        System.out.print("Vida máxima: ");
        p3.vidaMaxima = sc.nextInt();

        p3.vida = p3.vidaMaxima;

        System.out.print("Ataque: ");
        p3.ataque = sc.nextInt();

        System.out.print("Defensa: ");
        p3.defensa = sc.nextInt();

        System.out.print("Oro: ");
        p3.oro = sc.nextDouble();

        sc.nextLine();

        System.out.print("Arma: ");
        p3.arma = sc.nextLine();

        System.out.print("¿Es venenoso? (true/false): ");
        p3.esVenenoso = sc.nextBoolean();

        p3.estaVivo = true;

        // Mostrar fichas
        System.out.println("\n===== PERSONAJE 1 =====");
        System.out.println("Nombre: " + p1.nombre);
        System.out.println("Clase: " + p1.clase);
        System.out.println("Nivel: " + p1.nivel);
        System.out.println("Vida: " + p1.vida);
        System.out.println("Ataque: " + p1.ataque);
        System.out.println("Defensa: " + p1.defensa);
        System.out.println("Oro: " + p1.oro);

        System.out.println("\n===== PERSONAJE 2 =====");
        System.out.println("Nombre: " + p2.nombre);
        System.out.println("Clase: " + p2.clase);
        System.out.println("Nivel: " + p2.nivel);
        System.out.println("Vida: " + p2.vida);
        System.out.println("Ataque: " + p2.ataque);
        System.out.println("Defensa: " + p2.defensa);
        System.out.println("Oro: " + p2.oro);

        System.out.println("\n===== PERSONAJE 3 =====");
        System.out.println("Nombre: " + p3.nombre);
        System.out.println("Clase: " + p3.clase);
        System.out.println("Nivel: " + p3.nivel);
        System.out.println("Vida: " + p3.vida);
        System.out.println("Ataque: " + p3.ataque);
        System.out.println("Defensa: " + p3.defensa);
        System.out.println("Oro: " + p3.oro);

        // Poder
        int poder1 = p1.ataque * 3 + p1.defensa * 2 + p1.nivel * 10;
        int poder2 = p2.ataque * 3 + p2.defensa * 2 + p2.nivel * 10;
        int poder3 = p3.ataque * 3 + p3.defensa * 2 + p3.nivel * 10;

        if (poder1 >= poder2 && poder1 >= poder3) {
            System.out.println("\nEl personaje con mayor poder es " + p1.nombre);
        } else if (poder2 >= poder1 && poder2 >= poder3) {
            System.out.println("\nEl personaje con mayor poder es " + p2.nombre);
        } else {
            System.out.println("\nEl personaje con mayor poder es " + p3.nombre);
        }

        // Ataque
        int danio = p1.ataque - p3.defensa;

        if (danio < 0) {
            danio = 0;
        }

        if (p1.esVenenoso) {
            danio += 5;
        }

        p3.vida -= danio;

        if (p3.vida <= 0) {
            p3.vida = 0;
            p3.estaVivo = false;
        }

        // Mostrar estado
        System.out.println("\n===== DESPUÉS DEL ATAQUE =====");

        System.out.println(p1.nombre + " - Vida: " + p1.vida + " - Vivo: " + p1.estaVivo);
        System.out.println(p2.nombre + " - Vida: " + p2.vida + " - Vivo: " + p2.estaVivo);
        System.out.println(p3.nombre + " - Vida: " + p3.vida + " - Vivo: " + p3.estaVivo);

        // Curación
        p3.vida += 30;

        if (p3.vida > p3.vidaMaxima) {
            p3.vida = p3.vidaMaxima;
        }

        System.out.println("\nDespués de curarse:");
        System.out.println(p3.nombre + " tiene " + p3.vida + " de vida.");

        sc.close();
    }
}
