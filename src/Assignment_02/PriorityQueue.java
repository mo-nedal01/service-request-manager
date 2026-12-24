package Assignment_02;

public class PriorityQueue<T> {

    private class Node<T> {
        T data;
        int priority;
        Node<T> next;

        public Node(T data, int pri) {
            this.data = data;
            this.priority = pri;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public PriorityQueue() {
        this.head = null;
        this.size = 0;
    }

    public void add(T item, int pri) {
        Node<T> newNode = new Node<>(item, pri);

        if (head == null || pri < head.priority) {
            newNode.next = head;
            head = newNode;

        } else {
            Node<T> current = head;
            while (current.next != null && current.next.priority <= pri) {
                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;
        }
        size++;
    }

    public T poll() {
        if (isEmpty()) {
            System.out.println("Priority Queue Is Empty ...");
            return null;
        }

        T data = this.head.data;
        head = head.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Priority Queue Is Empty ...");
            return null;
        }
        return head.data;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public int size() {
        return this.size;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Priority Queue Is Empty ...");
            return;
        }
        Node<T> current = head;

        while (current != null) {
            System.out.println(current.data);
            System.out.println("--------------------");
            current = current.next;
        }
    }

    public boolean search(T item) {
        Node<T> current = head;

        while (current != null) {
            if (current.data.equals(item)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean remove(T item) {
        if (isEmpty()) {
            System.out.println("Priority Queue Is Empty ...");
            return false;
        }
        if (head.data == item) {
            head = head.next;
            size--;
            return true;
        }

        Node<T> current = head;

        while (current.next != null) {
            if (current.next.data == item) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        System.out.println("Request Not Found ...");
        return false;
    }

    public void restoreFirst(T item, int pri) {
        Node<T> newNode = new Node<>(item, pri);

        newNode.next = head;
        head = newNode;
        size++;
    }

}


