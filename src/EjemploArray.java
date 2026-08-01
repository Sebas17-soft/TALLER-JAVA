public class EjemploArray {

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

    }
}

//¿Acertaste?
//Sí. El programa imprime los números 10, 20 y 30, uno por línea.
//
//Error de índice fuera de rango.
//public class ErrorIndice {
//
//    public static void main(String[] args) {
//
//        int[] numeros = {10, 20, 30, 40};
//
//        System.out.println(numeros[4]);
//    }
//}
//
//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
//
//El arreglo tiene 4 elementos, cuyos índices válidos son 0, 1, 2 y 3. El programa intenta acceder al índice 4, que no existe, por eso Java genera la excepción.
