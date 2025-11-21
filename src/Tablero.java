import java.util.HashMap;

public class Tablero {

    private int tamaño;
    private HashMap<Integer, Escalera> escaleras = new HashMap<>();
    private HashMap<Integer, Serpiente> serpientes = new HashMap<>();

    public Tablero(int tamaño) {
        this.tamaño = tamaño;
    }

    public void agregarEscalera(int inicio, int fin) {
        escaleras.put(inicio, new Escalera(inicio, fin));
    }

    public void agregarSerpiente(int inicio, int fin) {
        serpientes.put(inicio, new Serpiente(inicio, fin));
    }

    // ---------------------------------------------------
    //       MÉTODO ACTUALIZADO CON AVISO DE CAÍDA
    // ---------------------------------------------------
    public void moverJugador(Jugador jugador, int pasos) throws JuegoException {

        int nuevaPos = jugador.getPosicion() + pasos;

        if (nuevaPos > tamaño) {
            System.out.println("Te pasaste de 100, no avanzas.");
            return;
        }

        jugador.setPosicion(nuevaPos);
        System.out.println(jugador.getNombre() + " avanza hasta la casilla " + nuevaPos);

        // -------- ESCALERA --------
        if (escaleras.containsKey(nuevaPos)) {
            Escalera e = escaleras.get(nuevaPos);
            System.out.println(jugador.getNombre() + " cayó en una ESCALERA → sube a " + e.getDestino());
            jugador.setPosicion(e.getDestino());
        }

        // -------- SERPIENTE --------
        else if (serpientes.containsKey(nuevaPos)) {
            Serpiente s = serpientes.get(nuevaPos);
            System.out.println(jugador.getNombre() + " cayó en una SERPIENTE → baja a " + s.getDestino());
            jugador.setPosicion(s.getDestino());
        }
    }

    // ---------------------------------------------------
    //     DIBUJO DEL TABLERO (CON DESTINO VISIBLE)
    // ---------------------------------------------------
    public void dibujar(Jugador j1, Jugador j2) {

        System.out.println("\n----- TABLERO -----\n");

        int numero = 100;

        for (int fila = 0; fila < 10; fila++) {

            for (int col = 0; col < 10; col++) {

                String contenido = "";

                // Jugadores
                if (j1.getPosicion() == numero) {
                    contenido = j1.getColor() + "J1" + "\u001B[0m";
                } else if (j2.getPosicion() == numero) {
                    contenido = j2.getColor() + "J2" + "\u001B[0m";
                }

                // Escaleras
                else if (escaleras.containsKey(numero)) {
                    Escalera e = escaleras.get(numero);
                    contenido = "\u001B[32m↑" + e.getDestino() + "\u001B[0m";
                }

                // Serpientes
                else if (serpientes.containsKey(numero)) {
                    Serpiente s = serpientes.get(numero);
                    contenido = "\u001B[31m↓" + s.getDestino() + "\u001B[0m";
                }

                // Normal
                else {
                    contenido = String.valueOf(numero);
                }

                // Alineación
                if (contenido.length() == 1) contenido = "   " + contenido;
                else if (contenido.length() == 2) contenido = "  " + contenido;
                else if (contenido.length() == 3) contenido = " " + contenido;

                System.out.print(contenido + " | ");

                numero--;
            }

            System.out.println();
        }

        System.out.println("\n--------------------\n");
    }
}
