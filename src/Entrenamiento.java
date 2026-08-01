public class Entrenamiento {

    public static void main(String[] args) {

        int experiencia = 0; // inicialización
        int sesiones = 0;

        while (experiencia < 100) { // condición

            experiencia += 5; // actualización del acumulador
            sesiones++; // contador

            System.out.println("Sesión " + sesiones + " → XP: " + experiencia);
        }

        System.out.println("Entrenamiento completo en " + sesiones + " sesiones");
    }
}


//20 sesiones
//¿Qué pasa si borras la línea experiencia += 5;?
//El programa entra en un ciclo infinito porque la experiencia nunca aumenta y la condición experiencia < 100 siempre será verdadera.
//
//Reescríbelo usando for. ¿Cuál de las dos versiones te parece más clara y por qué?
//public class
//
// EntrenamientoFor {
//
//    public static void main(String[] args) {
//
//        int sesiones = 0;
//
//        for (int experiencia = 0; experiencia < 100; experiencia += 5) {
//            sesiones++;
//            System.out.println("Sesión " + sesiones + " → XP: " + experiencia);
//        }
//
//        System.out.println("Entrenamiento completo en " + sesiones + " sesiones");
//    }
//}
//
//La versión con for es más clara porque reúne la inicialización, la condición y la actualización del ciclo en una sola línea, lo que facilita entender cómo funciona el bucle.
//
//for (int experiencia = 5; experiencia <= 100; experiencia += 5) {
//    sesiones++;
//    System.out.println("Sesión " + sesiones + " → XP: " + experiencia);
//}