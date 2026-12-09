import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Corredor {
    final String nombre;
    final Color color;
    int x;

    public Corredor(String nombre, Color color, int x) {
        this.nombre = nombre;
        this.color = color;
        this.x = x;
    }

    public int paso() {
        return ThreadLocalRandom.current().nextInt(3, 12);
    }
    public int pausa() {
        return ThreadLocalRandom.current().nextInt(60, 160);
    }
}
