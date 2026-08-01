import java.util.Scanner;

public class EstadoHeroe {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Vida del héroe: ");
        int vida = sc.nextInt();

        if (vida > 80) {
            System.out.println("EXCELENTE");
        } else if (vida > 50) {
            System.out.println("HERIDO");
        } else if (vida > 0) {
            System.out.println("CRÍTICO");
        } else {
            System.out.println("DERROTADO");
        }

        sc.close();
    }
}

//Como la condición es vida > 80, el valor 80 no cumple esa condición. Entonces pasa a la siguiente (vida > 50) y el héroe queda clasificado como HERIDO.
//
//Porque == compara si dos variables apuntan al mismo objeto en memoria, mientras que equals() y equalsIgnoreCase() comparan el contenido del texto. Para comparar palabras o frases siempre se debe usar equals() o equalsIgnoreCase().
