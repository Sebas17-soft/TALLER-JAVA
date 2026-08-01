public class DañosCombate {

    public static void main(String[] args) {

        int[] danios = {12, 25, 8, 30, 15, 22};

        System.out.println("El array tiene " + danios.length + " golpes registrados");
        System.out.println("El primer golpe fue de " + danios[0]);
        System.out.println("El último golpe fue de " + danios[danios.length - 1]);

        int suma = 0;

        for (int i = 0; i < danios.length; i++) {

            suma += danios[i];

            System.out.println("Golpe " + (i + 1) + ": " + danios[i]);
        }

        System.out.println("Daño total: " + suma);
    }
}

//¿Por qué se imprime (i + 1) y no i en el mensaje "Golpe N"?
//Porque los índices de un arreglo empiezan en 0, pero para el usuario es más natural numerar los golpes desde 1.
//
//¿Qué pasaría con i <= danios.length?
//El programa intentaría acceder a una posición que no existe (danios[6]) y produciría un error ArrayIndexOutOfBoundsException.
//
//¿Cuál es el índice del último elemento?
//El índice del último elemento es danios.length - 1. En este arreglo es 5.
