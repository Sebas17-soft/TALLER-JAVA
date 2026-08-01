public class BugScanner3 {

    public static void main(String[] args) {

        int i = 1;
        int suma = 0;

        while (i <= 10) {
            suma += i;
            i++;
        }

        System.out.println("La suma es: " + suma);
    }
}

//¿Cuál de las 3 partes del ciclo falta?
//Falta la actualización del ciclo.
//
//Escribe la línea que falta y dónde exactamente va.
//i++;
//Debe ir después de:
//suma += i;
//y antes de cerrar el while.
//
//Si alguien pone i++ antes de suma += i, ¿cuánto daría la suma?
//La suma sería 65, porque primero incrementa i y luego la suma empieza desde 2 hasta 11 (2+3+4+5+6+7+8+9+10+11 = 65). El resultado correcto es 55.
//
//Reescríbelo con for
//public class BugCicloFor {
//
//    public static void main(String[] args) {
//
//        int suma = 0;
//
//        for (int i = 1; i <= 10; i++) {
//            suma += i;
//        }
//
//        System.out.println("La suma es: " + suma);
//    }
//}
//
//¿Por qué con for este bug era imposible?
//Porque el for incluye la inicialización, la condición y la actualización en una sola estructura. Es mucho más difícil olvidar el incremento de la variable de control y evitar ciclos infinitos.

