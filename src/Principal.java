public class Principal {

    public static void main(String[] args) {

        Heroe h1 = new Heroe();
        h1.nombre = "Aria";
        h1.vida = 100;

        Heroe h2 = new Heroe();
        h2.nombre = "Kael";
        h2.vida = 150;

        System.out.println(h1.nombre + " - " + h1.vida);
        System.out.println(h2.nombre + " - " + h2.vida);
    }
}
