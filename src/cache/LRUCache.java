package cache;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import list.DoublyLinkedList;
import model.Node;

public class LRUCache<K, V> {

    private final int capacity;

    private final ConcurrentHashMap<K, Node<K, V>> map;

    private final DoublyLinkedList<K, V> list;

    private final ReentrantLock lock = new ReentrantLock();


    public LRUCache(int capacity) {

        if (capacity <= 0)
            throw new IllegalArgumentException(
                    "CAPACITY MUST BE GREATER THAN 0"
            );

        this.capacity = capacity;
        this.map = new ConcurrentHashMap<>();
        this.list = new DoublyLinkedList<>();
    }


    public V get(K key) {

        lock.lock();

        try {

            Node<K, V> node = map.get(key);

            if (node == null)
                return null;

            list.moveToTail(node);

            return node.value;

        } finally {

            lock.unlock();
        }
    }


    public void put(K key, V value) {

        lock.lock();

        try {

            Node<K, V> existing = map.get(key);

            // Key already exists
            if (existing != null) {

                existing.value = value;

                list.moveToTail(existing);

                return;
            }

            // Cache is full
            if (map.size() >= capacity) {

                Node<K, V> removed = list.removeFirst();

                map.remove(removed.key);
            }

            Node<K, V> node = new Node<>(key, value);

            map.put(key, node);

            list.addLast(node);

        } finally {

            lock.unlock();
        }
    }


    public V remove(K key) {

        lock.lock();

        try {

            Node<K, V> node = map.remove(key);

            if (node == null)
                return null;

            list.remove(node);

            return node.value;

        } finally {

            lock.unlock();
        }
    }


    public boolean containsKey(K key) {

        return map.containsKey(key);
    }


    public int size() {

        return map.size();
    }


    public void clear() {

        lock.lock();

        try {

            map.clear();

            list.clear();

        } finally {

            lock.unlock();
        }
    }
}