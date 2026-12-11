import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;

public class Corredor {
    final String nombre;
    Color color;
    int x;

    private final Velocidad normal = new VelocidadNormal();

    private Velocidad velocidad = normal;
    private boolean mitad = false;

    public Corredor(String nombre, int x, Color color) {
        this.nombre = nombre;
        this.x = x;
        this.color = color;
    }

    public int paso() {
        return ThreadLocalRandom.current().nextInt(3, 12);
    }

    public long pausa() {
        long p = velocidad.pausa();
        return mitad ? p * 2 : p; // el doble de pausa = la mitad de velocidad
    }

    public void mitadVelocidad() {
        mitad = !mitad; // un clic activa, otro clic desactiva
    }


    public Corredor copiar(String nombre) {
        return new Corredor(nombre, x, color);
    }

    public void acelerar(boolean activo) {
        velocidad = activo
            ? new VelocidadRapida(normal)
            : normal; 
    }

    public void colorRandom() {
    color = new Color(
                ThreadLocalRandom.current().nextInt(256),
                ThreadLocalRandom.current().nextInt(256),
                ThreadLocalRandom.current().nextInt(256));
    }
}
