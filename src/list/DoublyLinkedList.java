package list;

import model.Node;

public class DoublyLinkedList<K, V> {

    Node<K, V> head;
    Node<K, V> tail;

    public void addLast(Node<K, V> node) {

        if (head == null) {
            head = node;
            tail = node;
            return;
        }

        tail.next = node;
        node.prev = tail;
        tail = node;
    }

    public void remove(Node<K, V> node) {

        if (node.prev != null)
            node.prev.next = node.next;
        else
            head = node.next;

        if (node.next != null)
            node.next.prev = node.prev;
        else
            tail = node.prev;

        node.prev = null;
        node.next = null;
    }

    public Node<K, V> removeFirst() {

        if (head == null)
            return null;

        Node<K, V> node = head;

        remove(node);

        return node;
    }

    public void moveToTail(Node<K, V> node) {

        if (node == tail)
            return;

        remove(node);
        addLast(node);
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void clear() {
        
        head = null;
        tail = null;

    }
}