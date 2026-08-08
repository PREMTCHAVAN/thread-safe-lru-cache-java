import cache.LRUCache;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        LRUCache<Integer, String> cache = new LRUCache<>(100);

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                cache.put(i, "Value-" + i);
                cache.get(i);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        Thread t4 = new Thread(task);
        Thread t5 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();

        System.out.println("Final cache size: " + cache.size());
        System.out.println("Multi-thread test completed.");
    }
}