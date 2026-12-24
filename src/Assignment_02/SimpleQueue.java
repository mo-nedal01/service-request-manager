package Assignment_02;

public class SimpleQueue<T> {

    private static class Node<T> {

        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public SimpleQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {

        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }
        rear = newNode;
        size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty ...");
            return null;
        }
        T data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty ...");
            return null;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public int size() {
        return this.size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty ...");
            return;
        }

        Node<T> current = front;

        while (current != null) {
            System.out.println(current.data);
            System.out.println("--------------------");
            current = current.next;
        }
    }

    public boolean search(T item) {
        Node<T> current = front;

        while (current != null) {
            if (current.data.equals(item)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    public T removeLast() {
        if (isEmpty()) {
            System.out.println("Queue Is Empty ...");
            return null;
        }
        T data = rear.data;

        if (front == rear) {
            front = null;
            rear = null;
        } else {
            Node<T> current = front;

            while (current.next != rear) {
                current = current.next;
            }
            rear = current;
            rear.next = null;
        }
        size--;
        return data;
    }

}


