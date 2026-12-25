import java.util.concurrent.locks.ReentrantLock;

public class Forquilla {

    private final int num;
    private final ReentrantLock bloqueig = new ReentrantLock(true);

    public Forquilla(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void agafar() throws InterruptedException {
        bloqueig.lockInterruptibly();
    }

    public void deixar() {
        bloqueig.unlock();
    }
}