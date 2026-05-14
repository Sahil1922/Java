import java.util.Scanner;

class Node<T extends Comparable<T>> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
    }
}

class GenericLinkedList<T extends Comparable<T>> {
    Node<T> head;

    void insertFirst(T data) {
        Node<T> node = new Node<>(data);
        node.next = head;
        head = node;
    }

    void insertLast(T data) {
        Node<T> node = new Node<>(data);

        if (head == null) {
            head = node;
            return;
        }

        Node<T> temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = node;
    }

    void insertAtIndex(int index, T data) {
        if (index == 0) {
            insertFirst(data);
            return;
        }

        Node<T> node = new Node<>(data);
        Node<T> temp = head;

        for (int i = 0; i < index - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            return;
        }

        node.next = temp.next;
        temp.next = node;
    }

    void removeFirst() {
        if (head != null) {
            head = head.next;
        }
    }

    void removeLast() {
        if (head == null || head.next == null) {
            head = null;
            return;
        }

        Node<T> temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    void removeAtIndex(int index) {
        if (index == 0) {
            removeFirst();
            return;
        }

        Node<T> temp = head;

        for (int i = 0; i < index - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            return;
        }

        temp.next = temp.next.next;
    }

    int count() {
        int c = 0;
        Node<T> temp = head;

        while (temp != null) {
            c++;
            temp = temp.next;
        }

        return c;
    }

    T maximum() {
        if (head == null) {
            return null;
        }

        T max = head.data;
        Node<T> temp = head.next;

        while (temp != null) {
            if (temp.data.compareTo(max) > 0) {
                max = temp.data;
            }

            temp = temp.next;
        }

        return max;
    }

    void display() {
        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class GenericLinkedListTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GenericLinkedList<Integer> list = new GenericLinkedList<>();

        while (true) {
            System.out.println("1.Insert First");
            System.out.println("2.Insert Last");
            System.out.println("3.Insert At Index");
            System.out.println("4.Remove First");
            System.out.println("5.Remove Last");
            System.out.println("6.Remove At Index");
            System.out.println("7.Count");
            System.out.println("8.Maximum");
            System.out.println("9.Display");
            System.out.println("10.Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    list.insertFirst(sc.nextInt());
                    break;

                case 2:
                    list.insertLast(sc.nextInt());
                    break;

                case 3:
                    int index = sc.nextInt();
                    int value = sc.nextInt();
                    list.insertAtIndex(index, value);
                    break;

                case 4:
                    list.removeFirst();
                    break;

                case 5:
                    list.removeLast();
                    break;

                case 6:
                    list.removeAtIndex(sc.nextInt());
                    break;

                case 7:
                    System.out.println(list.count());
                    break;

                case 8:
                    System.out.println(list.maximum());
                    break;

                case 9:
                    list.display();
                    break;

                case 10:
                    System.exit(0);
            }
        }
    }
}