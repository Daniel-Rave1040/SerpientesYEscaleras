import java.util.Random;

public class Dado {

    Random random = new Random();

    public CaraDado tirar() {
        int numero = random.nextInt(6); // 0 a 5
        return CaraDado.values()[numero];
    }
}


