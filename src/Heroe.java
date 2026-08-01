public class Heroe {

    String nombre;
    int vida;
    boolean estaVivo;

}


//La IA utilizó un constructor, atributos private y métodos getters (getNombre() y getVida()). Ese código es correcto, pero todavía usa temas que no hemos visto en clase.
//
//Reescríbelo usando solo lo que sabes
//
//public class Heroe {
//
//    String nombre;
//    int vida;
//
//}
//public class Principal {
//
//    public static void main(String[] args) {
//
//        Heroe h1 = new Heroe();
//        h1.nombre = "Aria";
//        h1.vida = 100;
//
//        Heroe h2 = new Heroe();
//        h2.nombre = "Kael";
//        h2.vida = 150;
//
//        System.out.println(h1.nombre + " - " + h1.vida);
//        System.out.println(h2.nombre + " - " + h2.vida);
//    }
//}
//
//
//Pídele lo mismo con el filtro. ¿Obedeció?
//Sí. Después de usar el filtro obligatorio, la IA generó el código usando únicamente clases simples, atributos públicos, new Heroe() y asignaciones con el operador punto. No utilizó constructores ni getters/setters.
//
//Intentos necesarios: 1.
//
//
//¿Qué es un constructor y por qué me facilitaría la vida aquí?
//Un constructor es un método especial que se ejecuta automáticamente cuando se crea un objeto con new. Sirve para inicializar los atributos desde el momento de crear el objeto, evitando tener que asignarlos uno por uno. En este ejercicio facilitaría crear héroes con todos sus datos en una sola línea.
