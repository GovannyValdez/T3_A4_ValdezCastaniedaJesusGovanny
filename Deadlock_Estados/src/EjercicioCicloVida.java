
public class EjercicioCicloVida {

    public static void main(String[] args) throws InterruptedException {

        // Estado NEW
        Thread hilo = new Thread(() -> {
            try { Thread.sleep(3000); } catch (InterruptedException e) {}
        });
        System.out.println("1. Estado NEW:           " + hilo.getState());

        // Estado RUNNABLE
        hilo.start();
        System.out.println("2. Estado RUNNABLE:      " + hilo.getState());

        // Estado TIMED_WAITING
        Thread.sleep(500);
        System.out.println("3. Estado TIMED_WAITING: " + hilo.getState());

        // Estado WAITING
        Thread espera = new Thread(() -> {
            try { hilo.join(); } catch (InterruptedException e) {}
        });
        espera.start();
        Thread.sleep(200);
        System.out.println("4. Estado WAITING:       " + espera.getState());

        // Estado BLOCKED
        Object lock = new Object();
        Thread bloqueador = new Thread(() -> {
            synchronized (lock) {
                try { Thread.sleep(3000); } catch (InterruptedException e) {}
            }
        });
        Thread bloqueado = new Thread(() -> {
            synchronized (lock) { System.out.println("Entro al bloque"); }
        });
        bloqueador.start();
        Thread.sleep(100);
        bloqueado.start();
        Thread.sleep(100);
        System.out.println("5. Estado BLOCKED:       " + bloqueado.getState());

        // Estado TERMINATED
        hilo.join();
        System.out.println("6. Estado TERMINATED:    " + hilo.getState());
        System.out.println("   isAlive():            " + hilo.isAlive());
    }
}