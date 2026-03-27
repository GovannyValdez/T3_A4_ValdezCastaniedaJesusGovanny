
public class EjercicioDeadlock1 {
    static final Object recursoA = new Object();
    static final Object recursoB = new Object();

    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> {
            synchronized (recursoA) {
                System.out.println("Hilo1: lock en A");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (recursoB) {   // <-- PUNTO CRITICO
                    System.out.println("Hilo1: lock en B");
                }
            }
        });

        Thread hilo2 = new Thread(() -> {
            synchronized (recursoB) {
                System.out.println("Hilo2: lock en B");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (recursoA) {   // <-- PUNTO CRITICO
                    System.out.println("Hilo2: lock en A");
                }
            }
        });

        hilo1.start();
        hilo2.start();
    }
}
