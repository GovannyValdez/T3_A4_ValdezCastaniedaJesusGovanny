
import java.util.LinkedList;
import java.util.Queue;

public class EjercicioProductorConsumidor {
    static final Queue<Integer> cola = new LinkedList<>();
    static final int CAPACIDAD = 5;
    static final Object monitor = new Object();

    static class Productor implements Runnable {
        public void run() {
            int valor = 0;
            while (true) {
                synchronized (monitor) {
                    while (cola.size() == CAPACIDAD) {
                        try {
                            System.out.println("Productor WAITING: cola llena");
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt(); return;
                        }
                    }
                    cola.offer(valor);
                    System.out.println("Productor agrego: " + valor++);
                    monitor.notifyAll();
                }
                try { Thread.sleep(300); } catch (InterruptedException e) { return; }
            }
        }
    }

    static class Consumidor implements Runnable {
        public void run() {
            while (true) {
                synchronized (monitor) {
                    while (cola.isEmpty()) {
                        try {
                            System.out.println("Consumidor WAITING: cola vacia");
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt(); return;
                        }
                    }
                    int val = cola.poll();
                    System.out.println("Consumidor proceso: " + val);
                    monitor.notifyAll();
                }
                try { Thread.sleep(500); } catch (InterruptedException e) { return; }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread productor  = new Thread(new Productor(),  "Productor");
        Thread consumidor = new Thread(new Consumidor(), "Consumidor");
        productor.start();
        consumidor.start();
        Thread.sleep(5000);
        productor.interrupt();
        consumidor.interrupt();
    }
}
