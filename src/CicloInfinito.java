public class CicloInfinito {

    public static void main(String[] args) {

        int numero = 1;

        while (numero <= 5) {
            System.out.println(numero);
        }

    }
}

//¿Dónde está el error?
//Falta actualizar la variable numero con numero++;. Como nunca cambia su valor, la condición numero <= 5 siempre es verdadera y el ciclo nunca termina.
//
//Auditoría de la Misión 3.1
//-Las variables vida, oro y peleasGanadas fueron inicializadas antes del do-while.
//-La condición de salida contempla retirarse o morir: while (opcion != 4 && vida > 0).
//-La vida nunca supera 100 al descansar.
//-No se usaron métodos, constructores ni temas que aún no se han visto.
//
//¿Cuándo NO se puede convertir un while en un for?
//Cuando no se conoce de antemano cuántas veces se repetirá el ciclo o cuando la condición depende de eventos externos o de datos que cambian durante la ejecución. En esos casos, while es más adecuado.
