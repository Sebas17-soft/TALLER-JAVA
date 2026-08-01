public class Patrulla {

    public static void main(String[] args) {

        Heroe[] patrulla = new Heroe[4]; // 4 casillas

        for (int i = 0; i < patrulla.length; i++) {

            patrulla[i] = new Heroe(); // ← la línea que casi todos olvidan

            patrulla[i].nombre = "Guardia " + (i + 1);
            patrulla[i].vida = 50 + (i * 10);
            patrulla[i].estaVivo = true;
        }

        for (int i = 0; i < patrulla.length; i++) {

            System.out.println(patrulla[i].nombre + " → vida " + patrulla[i].vida);

        }

    }
}


//¿Cuántas veces aparece la palabra new en un programa correcto con 4 guardias?
//5 veces.
//
//
//1 vez en:
//Heroe[] patrulla = new Heroe[4];
//
//4 veces dentro del for:
//patrulla[i] = new Heroe();
//
//Total: 5 veces.
//
//
//¿Qué error exacto ocurre si borras la línea patrulla[i] = new Heroe();?
//Exception in thread "main" java.lang.NullPointerException
//Porque las posiciones del arreglo existen, pero los objetos Heroe todavía no han sido creados.
//
//¿Qué vida tiene patrulla[3]?
//50 + (3 × 10) = 80
