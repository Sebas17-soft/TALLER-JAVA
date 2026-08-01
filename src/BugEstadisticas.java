public class BugEstadisticas {

    public static void main(String[] args) {

        int[] temperaturas = {-5, -12, -3, -7};

        int maximo = temperaturas[0];
        int suma = 0;

        for (int i = 0; i < temperaturas.length; i++) {

            if (temperaturas[i] > maximo) {
                maximo = temperaturas[i];
            }

            suma += temperaturas[i];
        }

        double promedio = (double) suma / temperaturas.length;

        System.out.println("Máximo: " + maximo);
        System.out.println("Promedio: " + promedio);
    }
}

//¿Por qué el máximo imprime 0, pero 0 no está en el array?
//Porque el máximo se inicializó en 0. Como todos los números del arreglo son negativos, ninguno es mayor que 0, por eso el valor nunca cambia.
//
//int maximo = temperaturas[0];
//
//
//La suma es −27 y hay 4 elementos, así que el promedio debería ser −6.75. ¿Qué imprime realmente y por qué?
//Imprime -6.0 porque la división se hace entre dos enteros (int), lo que elimina la parte decimal antes de guardar el resultado en un double.
//
//double promedio = (double) suma / temperaturas.length;
//
//
//¿Por qué el bug 2 no se notaría si los valores fueran -4, -8, -12, -8?
//Porque la suma sería -32 y al dividir entre 4 el resultado es exactamente -8, sin decimales. En ese caso el error no se nota, aunque el programa sigue teniendo el mismo problema. Esto es peligroso porque parece funcionar correctamente, pero fallará cuando el promedio tenga parte decimal.
//Rúbrica
//+Inicializó el máximo con el primer elemento del arreglo.
//-Hizo el casting a double para calcular correctamente el promedio.
//-Convirtió correctamente el índice al número de mes usando +1.
//-Utilizó una bandera (boolean encontrado) para indicar si encontró el valor buscado.
//-No utilizó métodos, constructores, ArrayList ni temas que aún no se han visto.
//
//Retroalimentación
//El programa cumple correctamente con los requisitos del ejercicio y utiliza las estructuras vistas en clase.
//El cálculo del promedio y del valor máximo están implementados de forma adecuada.
//El código es claro, ordenado y fácil de entender.
//
//¿Qué se espera al enviarla?
//La IA debería mantener las partes que ya estaban correctas y corregir únicamente los errores señalados, sin modificar innecesariamente el resto del programa.
