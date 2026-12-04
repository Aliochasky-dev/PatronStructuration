package example2;


public class DList {

    // Nœud interne : chaque élément connaît son précédent et son suivant
    private class Node {
        Object data;
        Node prev, next;
        Node(Object d) { data = d; }
    }

    private Node head;   // tête de liste
    private Node tail;   // queue de liste
    private int size;    // nombre d'éléments

    public DList() { head = tail = null; size = 0; }

    // ----- Opérations en TÊTE -----
    public void insertFront(Object o) {
        Node n = new Node(o);
        if (head == null) { head = tail = n; }
        else { n.next = head; head.prev = n; head = n; }
        size++;
    }

    public Object removeFront() {
        if (head == null) return null;
        Object d = head.data;
        head = head.next;
        if (head != null) head.prev = null; else tail = null;
        size--;
        return d;
    }

    public Object getFront() { return head == null ? null : head.data; }

    // ----- Opérations en QUEUE (non utilisées par Stack, mais qui  existent) -----
    public void insertBack(Object o) {
        Node n = new Node(o);
        if (tail == null) { head = tail = n; }
        else { n.prev = tail; tail.next = n; tail = n; }
        size++;
    }

    public Object removeBack() {
        if (tail == null) return null;
        Object d = tail.data;
        tail = tail.prev;
        if (tail != null) tail.next = null; else head = null;
        size--;
        return d;
    }

    public Object getBack() { return tail == null ? null : tail.data; }

    // ----- Utilitaires -----
    public boolean isEmpty() { return size == 0; }
    public int size()        { return size; }
}