public class DañoMaximo {

    public static void main(String[] args) {

        int[] golpes = {12, 45, 8, 45, 30, 22};

        int maximo = golpes[0]; // ¿por qué NO 0?
        int posMax = 0;

        for (int i = 1; i < golpes.length; i++) {

            if (golpes[i] > maximo) {
                maximo = golpes[i];
                posMax = i;
            }
        }

        System.out.println("El golpe más fuerte fue de " + maximo);
        System.out.println("Ocurrió en el turno " + (posMax + 1));
    }
}


//Hay dos golpes de 45 (índices 1 y 3). ¿Cuál de los dos reporta el programa y por qué?
//Reporta el primer 45 (índice 1), porque la condición usa > y no actualiza el máximo cuando encuentra otro valor igual.
//
//¿Qué habría que cambiar para que reportara el último en vez del primero?
//Cambiar el operador > por >= para que también actualice el máximo cuando encuentre un valor igual.
//Es decir
//if (golpes[i] >= maximo) {
//
//¿Por qué el ciclo empieza en i = 1 y no en i = 0?
//Porque el primer elemento (golpes[0]) ya se tomó como valor inicial del máximo. No es necesario volver a compararlo consigo mismo.