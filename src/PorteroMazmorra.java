import java.util.Scanner;

public class PorteroMazmorra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nivel del héroe: ");
        int nivel = sc.nextInt();

        System.out.print("Vida actual: ");
        int vida = sc.nextInt();

        sc.nextLine();

        System.out.print("¿Perteneces al gremio? (si/no): ");
        String gremio = sc.nextLine();

        int nivelMinimo;

        if (gremio.equalsIgnoreCase("si")) {
            nivelMinimo = 5;
        } else {
            nivelMinimo = 10;
        }

        if (nivel >= nivelMinimo && vida > 0) {
            System.out.println("Puedes entrar a la mazmorra");
        } else {
            System.out.println("ACCESO DENEGADO");

            if (nivel < nivelMinimo) {
                System.out.println("Motivo: nivel insuficiente");
            }

            if (vida <= 0) {
                System.out.println("Motivo: estás derrotado");
            }
        }

        sc.close();
    }
}

//Porque hay un punto y coma (;) al final del if. Ese punto y coma termina la condición y el bloque siguiente se ejecuta siempre.
//
//if (nivel >= 10) {
//    System.out.println("...");
//}
//
//
//Se imprimen todos los mensajes desde el case 1 hasta el final, porque faltan las instrucciones break y el switch continúa ejecutando los siguientes casos.
//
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
