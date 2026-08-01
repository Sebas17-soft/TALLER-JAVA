public class BugEjercito {

    public static void main(String[] args) {

        Heroe[] equipo = new Heroe[3];

        for (int i = 0; i < equipo.length; i++) {

            equipo[i] = new Heroe();

            equipo[i].nombre = "Héroe " + i;
            equipo[i].vida = 100;

        }

        for (int i = 0; i < equipo.length; i++) {

            System.out.println(equipo[i].nombre);

        }

    }

}


//¿Cuál es la excepción exacta y por qué ocurre?
//Exception in thread "main" java.lang.NullPointerException
//
//¿Por qué ocurre?
//Porque el array fue creado con:
//
//Heroe[] equipo = new Heroe[3];
//
//pero los objetos Heroe todavía no existen. Cada posición del array es null hasta que se haga new Heroe().
//
//¿Qué línea falta y dónde va?
//Va como primera línea dentro del for:
//
//equipo[i] = new Heroe();
//
//Debe quedar así:
//for (int i = 0; i < equipo.length; i++) {
//    equipo[i] = new Heroe();
//    equipo[i].nombre = "Héroe " + i;
//    equipo[i].vida = 100;
//}
//
//
//¿Qué excepción es y por qué?
//Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException
//Porque el ciclo tiene:
//i <= equipo.length
//
//Cuando i vale 3, intenta acceder a
//equipo[3]
//
//pero el array solo tiene índices 0, 1 y 2.
//
//i < equipo.length
//
//
//¿Cuál es el índice máximo válido de este array?
//2
