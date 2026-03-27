import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class EjercicioMonitorEstados {

    static void monitorear(Thread... hilos) {
        ScheduledExecutorService monitor =
                Executors.newSingleThreadScheduledExecutor();
        monitor.scheduleAtFixedRate(() -> {
            System.out.println("\n=== MONITOR DE ESTADOS ===");
            for (Thread h : hilos) {
                System.out.printf("  %-15s -> %s%n", h.getName(), h.getState());
            }
        }, 0, 500, TimeUnit.MILLISECONDS);
    }

    public static void main(String[] args) throws InterruptedException {
        Object lockA = new Object();
        Object lockB = new Object();

        Thread dormido = new Thread(() -> {
            try { Thread.sleep(4000); } catch (InterruptedException e) {}
        }, "Dormido");

        Thread esperando = new Thread(() -> {
            synchronized (lockA) {
                try { lockA.wait(); } catch (InterruptedException e) {}
            }
        }, "Esperando");

        Thread bloqueador = new Thread(() -> {
            synchronized (lockB) {
                try { Thread.sleep(4000); } catch (InterruptedException e) {}
            }
        }, "Bloqueador");

        Thread bloqueado = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Bloqueado: obtuvo el lock");
            }
        }, "Bloqueado");

        monitorear(dormido, esperando, bloqueador, bloqueado);
        dormido.start(); esperando.start();
        bloqueador.start();
        Thread.sleep(200);
        bloqueado.start();

        Thread.sleep(5000);
        System.out.println("\nEstado final:");
        System.out.println("dormido:   " + dormido.getState());
        System.out.println("esperando: " + esperando.getState());
        System.exit(0);
    }
}
