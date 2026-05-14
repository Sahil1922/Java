package ArrayLIstandGenerics;
import java.util.*;

class Node<T> {
    T data;
    Node<T> next, prev;

    Node(T data) {
        this.data = data;
    }
}

class DLL<T> {
    private Node<T> head, tail;
    private int size;

    public void insertAtHead(T data) {
        Node<T> node = new Node<>(data);

        if (size == 0) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }

        size++;
    }

    public void insertAtTail(T data) {
        Node<T> node = new Node<>(data);

        if (size == 0) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        size++;
    }

    public void insertAtIndex(T data, int index) {
        if (index < 0 || index > size)
            throw new RuntimeException();

        if (index == 0) {
            insertAtHead(data);
            return;
        }

        if (index == size) {
            insertAtTail(data);
            return;
        }

        Node<T> temp = getNode(index - 1);
        Node<T> node = new Node<>(data);

        node.next = temp.next;
        node.prev = temp;

        temp.next.prev = node;
        temp.next = node;

        size++;
    }

    public T deleteAtHead() {
        if (size == 0)
            return null;

        T value = head.data;

        if (size == 1) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        size--;
        return value;
    }

    public T deleteAtTail() {
        if (size == 0)
            return null;

        T value = tail.data;

        if (size == 1) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }

        size--;
        return value;
    }

    public T deleteAtIndex(int index) {
        if (size == 0)
            return null;

        if (index < 0 || index >= size)
            throw new RuntimeException();

        if (index == 0)
            return deleteAtHead();

        if (index == size - 1)
            return deleteAtTail();

        Node<T> temp = getNode(index);

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        size--;
        return temp.data;
    }

    private Node<T> getNode(int index) {
        Node<T> temp = head;

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp;
    }

    public void display() {
        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}

public class GenDLL {

    private static void printValue(Integer val) {
        System.out.print(val == null ? "LE " : val + " ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DLL<Integer> list = new DLL<>();

        try {

            while (true) {

                int choice = sc.nextInt();

                if (choice == -1)
                    break;

                switch (choice) {

                    case 1:
                        list.insertAtHead(sc.nextInt());
                        break;

                    case 2:
                        list.insertAtTail(sc.nextInt());
                        break;

                    case 3:
                        int index = sc.nextInt();
                        int value = sc.nextInt();
                        list.insertAtIndex(value, index);
                        break;

                    case 4:
                        printValue(list.deleteAtHead());
                        break;

                    case 5:
                        printValue(list.deleteAtTail());
                        break;

                    case 6:
                        printValue(list.deleteAtIndex(sc.nextInt()));
                        break;

                    case 7:
                        list.display();
                        break;

                    default:
                        throw new RuntimeException();
                }
            }

        } catch (Exception e) {
            System.out.print("INVALID INPUT");
        }
    }
}