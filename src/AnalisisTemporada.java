import java.util.Scanner;

public class AnalisisTemporada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] oro = new int[12];

        int total = 0;
        int mayor;
        int menor;
        int posMayor = 0;
        int posMenor = 0;
        int mesesSobrePromedio = 0;

        // Leer los 12 meses
        for (int i = 0; i < oro.length; i++) {
            System.out.print("Oro del mes " + (i + 1) + ": ");
            oro[i] = sc.nextInt();
        }

        // Inicializar mayor y menor
        mayor = oro[0];
        menor = oro[0];

        // Recorrer para calcular total, mayor y menor
        for (int i = 0; i < oro.length; i++) {

            total += oro[i];

            if (oro[i] > mayor) {
                mayor = oro[i];
                posMayor = i;
            }

            if (oro[i] < menor) {
                menor = oro[i];
                posMenor = i;
            }
        }

        // Promedio
        double promedio = (double) total / oro.length;

        // Contar meses sobre el promedio
        for (int i = 0; i < oro.length; i++) {

            if (oro[i] > promedio) {
                mesesSobrePromedio++;
            }
        }

        // Buscar un valor
        System.out.print("\nIngrese un valor de oro para buscar: ");
        int buscar = sc.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < oro.length; i++) {

            if (oro[i] == buscar) {
                System.out.println("Se encontró en el mes " + (i + 1));
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Ese valor no aparece en ningún mes.");
        }

        // Resultados
        System.out.println("\n===== ANÁLISIS =====");
        System.out.println("Total anual: " + total);
        System.out.println("Promedio mensual: " + promedio);
        System.out.println("Mejor mes: " + (posMayor + 1) + " con " + mayor);
        System.out.println("Peor mes: " + (posMenor + 1) + " con " + menor);
        System.out.println("Meses sobre el promedio: " + mesesSobrePromedio);
        System.out.println("Diferencia entre el mejor y el peor mes: " + (mayor - menor));

        // BONUS
        System.out.println("\n===== RESUMEN =====");

        for (int i = 0; i < oro.length; i++) {

            if (oro[i] > promedio) {
                System.out.println("Mes " + (i + 1) + ": ▲ " + oro[i]);
            } else {
                System.out.println("Mes " + (i + 1) + ": ▼ " + oro[i]);
            }
        }

        sc.close();
    }
}
