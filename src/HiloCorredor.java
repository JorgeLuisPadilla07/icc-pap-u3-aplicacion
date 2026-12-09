/**
 * HiloCorredor clase hilo
 * 
 */
public class HiloCorredor extends Thread {
    private final Corredor corredor;
    private final Pista pista;

    public HiloCorredor(Corredor corredor, Pista pista) {
        super(corredor.nombre);
        this.corredor = corredor;
        this.pista = pista;
    }

    //Al ser un hilo
    //Sobreescribir el metodo run

    @Override
    public void run() {
        try {
            while (pista.avanzar(corredor)) {
                Thread.sleep(pista.pausa(corredor));    
            }
        } catch (InterruptedException e) {
        }
    }
    
}
