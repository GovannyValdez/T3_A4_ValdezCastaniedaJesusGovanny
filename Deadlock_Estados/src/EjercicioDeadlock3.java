
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class EjercicioDeadlock3 {

    static class Cuenta {
        final ReentrantLock lock = new ReentrantLock();
        private double saldo;
        Cuenta(double saldo) { this.saldo = saldo; }
        void retirar(double monto)   { this.saldo -= monto; }
        void depositar(double monto) { this.saldo += monto; }
        double getSaldo() { return saldo; }
    }

    static void transferirConTimeout(Cuenta de, Cuenta a, double monto) {
        while (true) {
            try {
                if (de.lock.tryLock(1, TimeUnit.SECONDS)) {
                    try {
                        if (a.lock.tryLock(1, TimeUnit.SECONDS)) {
                            try {
                                de.retirar(monto);
                                a.depositar(monto);
                                System.out.println(Thread.currentThread().getName()
                                    + " transferio $" + monto);
                                return;
                            } finally { a.lock.unlock(); }
                        }
                    } finally { de.lock.unlock(); }
                }
                TimeUnit.MILLISECONDS.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public static void main(String[] args) {
        Cuenta c1 = new Cuenta(1000);
        Cuenta c2 = new Cuenta(500);
        Thread t1 = new Thread(() -> transferirConTimeout(c1, c2, 200), "Hilo-A");
        Thread t2 = new Thread(() -> transferirConTimeout(c2, c1, 100), "Hilo-B");
        t1.start();
        t2.start();
    }
}