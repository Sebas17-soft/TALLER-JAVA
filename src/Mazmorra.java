public class Mazmorra {

    public static void main(String[] args) {

        Enemigo goblin = new Enemigo();

        goblin.nombre = "Goblin";
        goblin.vida = 50;
        goblin.ataque = 10;
        goblin.recompensaOro = 25.0;
        goblin.esJefe = false;

        Enemigo dragon = new Enemigo();

        dragon.nombre = "Dragón";
        dragon.vida = 300;
        dragon.ataque = 40;
        dragon.recompensaOro = 500.0;
        dragon.esJefe = true;

        System.out.println("Enemigos en la mazmorra:");
        System.out.println("- " + goblin.nombre + " (vida " + goblin.vida + ")");
        System.out.println("- " + dragon.nombre + " (vida " + dragon.vida + ")");

        if (dragon.esJefe) {
            System.out.println(dragon.nombre + " es un JEFE. ¡Cuidado!");
        }

    }
}

//¿Cuántos objetos Enemigo existen en memoria al terminar el programa?
//Existen 2 objetos: goblin y dragon.
//
//Si escribo goblin.vida = 0;, ¿cambia algo en dragon? ¿Por qué?
//No. Porque goblin y dragon son dos objetos diferentes y cada uno tiene sus propios atributos.
//
//¿Qué valor tendría goblin.vida si nunca lo asignara?
//Tendría el valor 0, porque ese es el valor por defecto de los atributos de tipo int.
