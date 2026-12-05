import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ThreadLocalRandom;

public class SharedBuffer {
    Queue<Integer> q = new LinkedList<>();

    synchronized public void consume(){
        while(q.isEmpty()){
            try {
                System.out.printf("[%s] Buffer is empty; waiting to consume%n", Thread.currentThread().getName());
                wait();
            } catch (InterruptedException _) {}
        }

        int value = q.poll();
        System.out.printf("[%s] Consumed %d (buffer size: %d)%n", Thread.currentThread().getName(), value, q.size());
        try {
            Thread.sleep(10000);
        } catch (InterruptedException _) {}
        notifyAll();
    }

    synchronized public void produce(){
        while(q.size() == 5){
            try {
                System.out.printf("[%s] Buffer is full; waiting to produce%n", Thread.currentThread().getName());
                wait();
            } catch (InterruptedException _) {}
        }

        int value = ThreadLocalRandom.current().nextInt();
        q.add(value);
        System.out.printf("[%s] Produced %d (buffer size: %d)%n", Thread.currentThread().getName(), value, q.size());
        try {
            Thread.sleep(10000);
        } catch (InterruptedException _) {}
        notifyAll();
    }
}
