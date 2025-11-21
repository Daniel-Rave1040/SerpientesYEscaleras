import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            Tablero tablero = new Tablero(100);

            // Serpientes
            tablero.agregarSerpiente(14, 7);
            tablero.agregarSerpiente(31, 19);
            tablero.agregarSerpiente(47, 25);
            tablero.agregarSerpiente(88, 36);

            // Escaleras
            tablero.agregarEscalera(4, 14);
            tablero.agregarEscalera(9, 31);
            tablero.agregarEscalera(20, 38);
            tablero.agregarEscalera(28, 84);

            Jugador jugador1 = new Jugador("Jugador 1", "\u001B[34m");
            Jugador jugador2 = new Jugador("Jugador 2", "\u001B[34m");

            Dado dado = new Dado();

            System.out.println("=== JUEGO DE SERPIENTES Y ESCALERAS ===\n");

            while (true) {

                // ----------------- Turno J1 -----------------
                System.out.println("\nTurno de " + jugador1.getColor() + jugador1.getNombre() + "\u001B[0m");
                System.out.print("Presiona ENTER para tirar dado...");
                sc.nextLine();

                CaraDado tiro1 = dado.tirar();
                int av1 = tiro1.getValor();
                System.out.println("Sacaste " + tiro1 + " → avanzas " + av1);

                tablero.moverJugador(jugador1, av1);

                tablero.dibujar(jugador1, jugador2);

                if (jugador1.getPosicion() == 100) {
                    System.out.println("\nGanó " + jugador1.getNombre());
                    break;
                }

                // ----------------- Turno J2 -----------------
                System.out.println("\nTurno de " + jugador2.getColor() + jugador2.getNombre() + "\u001B[0m");
                System.out.print("Presiona ENTER para tirar dado...");
                sc.nextLine();

                CaraDado tiro2 = dado.tirar();
                int av2 = tiro2.getValor();
                System.out.println("Sacaste " + tiro2 + " → avanzas " + av2);

                tablero.moverJugador(jugador2, av2);

                tablero.dibujar(jugador1, jugador2);

                if (jugador2.getPosicion() == 100) {
                    System.out.println("\n Ganó " + jugador2.getNombre());
                    break;
                }
            }

        } catch (JuegoException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
