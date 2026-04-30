
import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {

    static Queue<Integer> queue = new LinkedList<>();
    static int capacity = 3;

    public static void main(String[] args) {
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                synchronized (queue) {
                    while (queue.size() == capacity) {
                        try {
                            System.out.println("Buffer full. Producer waiting...");
                            queue.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    queue.add(i);
                    System.out.println("Produced: " + i + " | Buffer: " + queue);
                    queue.notifyAll();
                }
                try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                synchronized (queue) {
                    while (queue.isEmpty()) {
                        try {
                            System.out.println("Buffer empty. Consumer waiting...");
                            queue.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    int item = queue.poll();
                    System.out.println("Consumed: " + item + " | Buffer: " + queue);
                    queue.notifyAll();
                }
                try { Thread.sleep(800); } catch (InterruptedException e) { e.printStackTrace(); }
            }
        });

        producer.start();
        consumer.start();
    }
}
