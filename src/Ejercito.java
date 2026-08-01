public class Ejercito {

    public static void main(String[] args) {

        Heroe[] equipo = new Heroe[3];

        for (int i = 0; i < equipo.length; i++) {

            equipo[i] = new Heroe();
            equipo[i].nombre = "Héroe " + (i + 1);
            equipo[i].vida = 100;
            equipo[i].estaVivo = true;

        }

        System.out.println("=== EJÉRCITO ===");

        for (int i = 0; i < equipo.length; i++) {

            System.out.println(
                    equipo[i].nombre +
                            " - Vida: " + equipo[i].vida +
                            " - Vivo: " + equipo[i].estaVivo);

        }

    }

}
