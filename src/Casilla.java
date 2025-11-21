public class Casilla {
    protected int inicio;
    protected int destino;

    public Casilla(int inicio, int destino) {
        this.inicio = inicio;
        this.destino = destino;
    }

    public int getInicio() {
        return inicio;
    }

    public int getDestino() {
        return destino;
    }
}
