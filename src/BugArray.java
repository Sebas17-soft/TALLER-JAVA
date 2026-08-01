public class BugArray {

    public static void main(String[] args) {

        int[] vidas = {100, 85, 60, 40};

        for (int i = 0; i < vidas.length; i++) {
            System.out.println("Héroe " + i + ": " + vidas[i]);
        }

        System.out.println("Total de héroes: " + vidas.length);
    }
}

//¿Cuántas líneas alcanza a imprimir antes de caerse? ¿Cuál es el mensaje de error exacto?
//
//Imprime 4 líneas:
//
//Héroe 0: 100
//Héroe 1: 85
//Héroe 2: 60
//Héroe 3: 40
//
//Después aparece el error:
//
//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
//
//¿Por qué i <= vidas.length es incorrecto? Escribe el índice máximo válido.
//Porque el último índice válido de un arreglo es vidas.length - 1. Si se usa <=, el ciclo intenta acceder a vidas[4], pero ese índice no existe.
//
//El índice máximo válido es 3.
//
//¿Por qué vidas.length() no compila? ¿Cuál es la diferencia con String?
//Porque los arreglos usan la propiedad length sin paréntesis. En cambio, String utiliza el método length() con paréntesis.
//int[] numeros = {1, 2, 3};
//System.out.println(numeros.length);
//
//String nombre = "Juan";
//System.out.println(nombre.length());
//
//Corrige ambos y verifica.
//Se cambia:
//
//i <= vidas.length
//
//por
//
//i < vidas.length
//
//y
//
//vidas.length()
//
//por
//
//vidas.length
//
//Con esas correcciones el programa funciona correctamente.
