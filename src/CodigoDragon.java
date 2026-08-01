import java.util.Scanner;

public class CodigoDragon {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Personaje[] equipo = null;

        int opcion;

        do {

            System.out.println("\n==============================");
            System.out.println("     CÓDIGO DRAGÓN v1.0");
            System.out.println("==============================");
            System.out.println("1. Crear el escuadrón");
            System.out.println("2. Ver el escuadrón");
            System.out.println("3. Combate");
            System.out.println("4. Tienda");
            System.out.println("5. Estadísticas");
            System.out.println("6. Buscar héroe");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:

                    System.out.print("¿Cuántos héroes tendrá el escuadrón? ");
                    int cantidad = sc.nextInt();
                    sc.nextLine();

                    equipo = new Personaje[cantidad];

                    for (int i = 0; i < equipo.length; i++) {

                        equipo[i] = new Personaje();

                        System.out.println("\nHéroe " + (i + 1));

                        System.out.print("Nombre: ");
                        equipo[i].nombre = sc.nextLine();

                        System.out.print("Clase: ");
                        equipo[i].clase = sc.nextLine();

                        System.out.print("Nivel: ");
                        equipo[i].nivel = sc.nextInt();

                        System.out.print("Vida máxima: ");
                        equipo[i].vidaMaxima = sc.nextInt();

                        equipo[i].vida = equipo[i].vidaMaxima;

                        System.out.print("Ataque: ");
                        equipo[i].ataque = sc.nextInt();

                        System.out.print("Defensa: ");
                        equipo[i].defensa = sc.nextInt();

                        System.out.print("Oro: ");
                        equipo[i].oro = sc.nextDouble();

                        equipo[i].estaVivo = true;

                        sc.nextLine();

                    }

                    System.out.println("\nEscuadrón creado correctamente.");

                    break;

                case 2:

                    if (equipo == null) {

                        System.out.println("Primero debes crear el escuadrón.");

                    } else {

                        System.out.println("\n===== ESCUADRÓN =====");

                        for (int i = 0; i < equipo.length; i++) {

                            System.out.println("-------------------------");
                            System.out.println("Héroe " + (i + 1));
                            System.out.println("Nombre: " + equipo[i].nombre);
                            System.out.println("Clase: " + equipo[i].clase);
                            System.out.println("Nivel: " + equipo[i].nivel);
                            System.out.println("Vida: " + equipo[i].vida + "/" + equipo[i].vidaMaxima);
                            System.out.println("Ataque: " + equipo[i].ataque);
                            System.out.println("Defensa: " + equipo[i].defensa);
                            System.out.println("Oro: " + equipo[i].oro);
                            System.out.println("Vivo: " + equipo[i].estaVivo);

                        }

                    }

                    break;

                case 3:

                    if (equipo == null) {

                        System.out.println("Primero debes crear el escuadrón.");

                    } else {

                        System.out.print("Elige el índice del héroe (1-" + equipo.length + "): ");
                        int indice = sc.nextInt();
                        sc.nextLine();

                        if (indice >= 1 && indice <= equipo.length) {

                            Personaje heroe = equipo[indice - 1];

                            int vidaEnemigo = 80;
                            int ataqueEnemigo = 15;

                            while (heroe.vida > 0 && vidaEnemigo > 0) {

                                int danioHeroe = heroe.ataque;
                                vidaEnemigo -= danioHeroe;

                                if (vidaEnemigo < 0) {
                                    vidaEnemigo = 0;
                                }

                                System.out.println(heroe.nombre + " golpea al enemigo.");
                                System.out.println("Vida del enemigo: " + vidaEnemigo);

                                if (vidaEnemigo > 0) {

                                    int danioEnemigo = ataqueEnemigo - heroe.defensa;

                                    if (danioEnemigo < 0) {
                                        danioEnemigo = 0;
                                    }

                                    heroe.vida -= danioEnemigo;

                                    if (heroe.vida < 0) {
                                        heroe.vida = 0;
                                    }

                                    System.out.println("El enemigo ataca.");
                                    System.out.println("Vida de " + heroe.nombre + ": " + heroe.vida);

                                }

                            }

                            if (heroe.vida > 0) {

                                System.out.println("¡Has ganado el combate!");
                                heroe.oro += 100;
                                heroe.nivel++;

                            } else {

                                System.out.println("Has sido derrotado.");
                                heroe.estaVivo = false;

                            }

                        } else {

                            System.out.println("Índice inválido.");

                        }

                    }

                    break;

                case 4:

                    if (equipo == null) {

                        System.out.println("Primero debes crear el escuadrón.");

                    } else {

                        System.out.print("Elige el héroe (1-" + equipo.length + "): ");
                        int indice = sc.nextInt();

                        if (indice >= 1 && indice <= equipo.length) {

                            Personaje heroe = equipo[indice - 1];

                            System.out.println("\n===== TIENDA =====");
                            System.out.println("1. Poción pequeña (+20 vida) - 20 oro");
                            System.out.println("2. Poción grande (+50 vida) - 50 oro");
                            System.out.print("Opción: ");

                            int compra = sc.nextInt();

                            switch (compra) {

                                case 1:

                                    if (heroe.oro >= 20) {

                                        heroe.oro -= 20;
                                        heroe.vida += 20;

                                        if (heroe.vida > heroe.vidaMaxima) {
                                            heroe.vida = heroe.vidaMaxima;
                                        }

                                        System.out.println("Compraste una poción pequeña.");

                                    } else {

                                        System.out.println("No tienes suficiente oro.");

                                    }

                                    break;

                                case 2:

                                    if (heroe.oro >= 50) {

                                        heroe.oro -= 50;
                                        heroe.vida += 50;

                                        if (heroe.vida > heroe.vidaMaxima) {
                                            heroe.vida = heroe.vidaMaxima;
                                        }

                                        System.out.println("Compraste una poción grande.");

                                    } else {

                                        System.out.println("No tienes suficiente oro.");

                                    }

                                    break;

                                default:

                                    System.out.println("Opción inválida.");

                            }

                        } else {

                            System.out.println("Índice inválido.");

                        }

                    }

                    break;

                case 5:

                    if (equipo == null) {

                        System.out.println("Primero debes crear el escuadrón.");

                    } else {

                        double oroTotal = 0;
                        int vidaTotal = 0;
                        int vivos = 0;

                        int posMayor = 0;
                        int posMenor = 0;

                        for (int i = 0; i < equipo.length; i++) {

                            oroTotal += equipo[i].oro;
                            vidaTotal += equipo[i].vida;

                            int poderActual = equipo[i].ataque * 3 + equipo[i].defensa * 2 + equipo[i].nivel * 10;
                            int poderMayor = equipo[posMayor].ataque * 3 + equipo[posMayor].defensa * 2 + equipo[posMayor].nivel * 10;
                            int poderMenor = equipo[posMenor].ataque * 3 + equipo[posMenor].defensa * 2 + equipo[posMenor].nivel * 10;

                            if (poderActual > poderMayor) {
                                posMayor = i;
                            }

                            if (poderActual < poderMenor) {
                                posMenor = i;
                            }

                            if (equipo[i].estaVivo) {
                                vivos++;
                            }

                        }

                        double promedioVida = 0;

                        if (equipo.length > 0) {
                            promedioVida = (double) vidaTotal / equipo.length;
                        }

                        System.out.println("\n===== ESTADÍSTICAS =====");
                        System.out.println("Oro total: " + oroTotal);
                        System.out.println("Vida promedio: " + promedioVida);
                        System.out.println("Más fuerte: " + equipo[posMayor].nombre);
                        System.out.println("Más débil: " + equipo[posMenor].nombre);
                        System.out.println("Héroes vivos: " + vivos);

                    }

                    break;

                case 6:

                    if (equipo == null) {

                        System.out.println("Primero debes crear el escuadrón.");

                    } else {

                        System.out.print("Ingrese el nombre del héroe: ");
                        String buscar = sc.nextLine();

                        int posicion = -1;

                        for (int i = 0; i < equipo.length; i++) {

                            if (equipo[i].nombre.equalsIgnoreCase(buscar)) {
                                posicion = i;
                                break;
                            }

                        }

                        if (posicion == -1) {

                            System.out.println("El héroe no existe.");

                        } else {

                            System.out.println("\n===== FICHA DEL HÉROE =====");
                            System.out.println("Nombre: " + equipo[posicion].nombre);
                            System.out.println("Clase: " + equipo[posicion].clase);
                            System.out.println("Nivel: " + equipo[posicion].nivel);
                            System.out.println("Vida: " + equipo[posicion].vida + "/" + equipo[posicion].vidaMaxima);
                            System.out.println("Ataque: " + equipo[posicion].ataque);
                            System.out.println("Defensa: " + equipo[posicion].defensa);
                            System.out.println("Oro: " + equipo[posicion].oro);
                            System.out.println("Vivo: " + equipo[posicion].estaVivo);

                        }

                    }

                    break;

                case 7:

                    System.out.println("\n===== RESUMEN FINAL =====");

                    if (equipo != null) {

                        for (int i = 0; i < equipo.length; i++) {

                            System.out.println(
                                    equipo[i].nombre +
                                            " | Nivel: " + equipo[i].nivel +
                                            " | Vida: " + equipo[i].vida +
                                            " | Oro: " + equipo[i].oro);

                        }

                    }

                    System.out.println("¡Gracias por jugar Código Dragón!");

                    break;

                default:

                    System.out.println("Opción inválida.");

                    break;

            } // ← Cierra el switch

        } while (opcion != 7); // ← Cierra el do-while

        sc.close();

    } // ← Cierra el main

} // ← Cierra la clase