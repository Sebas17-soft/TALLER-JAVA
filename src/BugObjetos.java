public class BugObjetos {

    public static void main(String[] args) {

        Heroe h1 = new Heroe();
        h1.nombre = "Aria";
        h1.vida = 100;

        Heroe h2 = new Heroe();
        h2.nombre = "Kael";
        h2.vida = 150;

        Heroe h3 = new Heroe();
        h3.nombre = "Nyx";

        System.out.println("h1: " + h1.nombre + " - " + h1.vida);
        System.out.println("h2: " + h2.nombre + " - " + h2.vida);
        System.out.println("h3: " + h3.nombre + " - " + h3.vida);
    }
}


//¿Qué línea impide que compile y qué dice el compilador?
//La línea:
//
//h3.nombre = "Nyx";
//
//produce un error porque h3 fue declarado pero nunca fue creado con new.
//
//El compilador indica:
//
//variable h3 might not have been initialized
//
//¿Qué le falta a h3?
//Le falta crear el objeto con new Heroe().
//
//¿Por qué h1 imprime "Kael - 150" en vez de "Aria - 100"?
//Porque la instrucción:
//
//Heroe h2 = h1;
//
//no crea un nuevo objeto. h1 y h2 apuntan al mismo objeto en memoria. Al modificar h2 también cambia h1.
//
//Dibuja el diagrama de memoria
//Antes del arreglo:
//
//h1 ─────┐
//         │
//h2 ─────┘──► Heroe
//              nombre = "Kael"
//              vida = 150
//
//h3 (sin inicializar)
//
//Los dos apuntan al mismo objeto.
//
//
//Debe hacerse así:
//Heroe h2 = new Heroe();
//
//h2.nombre = "Kael";
//h2.vida = 150;
//
//¿Cuántos new debe haber con tres héroes distintos?
//Debe haber 3 instrucciones new, una para cada héroe.
//
//Heroe h1 = new Heroe();
//Heroe h2 = new Heroe();
//Heroe h3 = new Heroe();