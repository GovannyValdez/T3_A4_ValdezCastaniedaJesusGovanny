
public class EjercicioDeadlock2 {
    static final Object recursoA = new Object();
    static final Object recursoB = new Object();
    static final Object lockColision = new Object();

    static void operacionSegura(Object r1, Object r2, String nombre) {
        int h1 = System.identityHashCode(r1);
        int h2 = System.identityHashCode(r2);

        Object primero = (h1 < h2) ? r1 : r2;
        Object segundo = (h1 < h2) ? r2 : r1;

        if (h1 == h2) {
            synchronized (lockColision) {
                synchronized (r1) { synchronized (r2) {
                    System.out.println(nombre + ": operacion completada");
                }}
            }
        } else {
            synchronized (primero) {
                synchronized (segundo) {
                    System.out.println(nombre + ": operacion completada");
                }
            }
        }
    }

    public static void main(String[] args) {
        Thread hilo1 = new Thread(() -> operacionSegura(recursoA, recursoB, "Hilo1"));
        Thread hilo2 = new Thread(() -> operacionSegura(recursoB, recursoA, "Hilo2"));
        hilo1.start();
        hilo2.start();
    }
}
