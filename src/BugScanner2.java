import java.util.Scanner;

public class BugScanner2  {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe tu clase (guerrero/mago): ");
        String clase = sc.nextLine();

        System.out.print("Nivel: ");
        int nivel = sc.nextInt();

        if (clase.equalsIgnoreCase("guerrero")) {
            System.out.println("Tienes armadura pesada");
        }

        if (nivel >= 10) {
            System.out.println("Puedes usar magia avanzada");
        }

        switch (nivel) {
            case 1:
                System.out.println("Novato");
                break;
            case 2:
                System.out.println("Aprendiz");
                break;
            case 3:
                System.out.println("Veterano");
                break;
            default:
                System.out.println("Nivel no registrado");
        }

        sc.close();
    }
}

//Porque el operador == compara si dos variables hacen referencia al mismo objeto en memoria, no compara el contenido del texto.
//
//if (clase.equalsIgnoreCase("guerrero")) {
//
//Porque hay un punto y coma (;) al final del if. Ese punto y coma termina la condición y el bloque siguiente se ejecuta siempre.
//
//if (nivel >= 10) {
//    System.out.println("...");
//}
//
//Se imprimen todos los mensajes desde el case 1 hasta el final, porque faltan las instrucciones break y el switch continúa ejecutando los siguientes casos.
//
//switch (nivel) {
//    case 1:
//        System.out.println("Nivel 1");
//        break;
//    case 2:
//        System.out.println("Nivel 2");
//        break;
//    case 3:
//        System.out.println("Nivel 3");
//        break;
//    default:
//        System.out.println("Nivel desconocido");
//}