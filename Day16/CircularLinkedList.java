package Day16;

public class CircularLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head = null;
    static Node tail = null;

    // Insert at beginning
    static void insertBeginning(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    // Insert at end
    static void insertEnd(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Delete by value
    static void delete(int value) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        Node previous = tail;

        do {
            if (temp.data == value) {

                if (head == tail) {
                    head = tail = null;
                } else {
                    previous.next = temp.next;

                    if (temp == head) {
                        head = temp.next;
                    }

                    if (temp == tail) {
                        tail = previous;
                    }

                    tail.next = head;
                }

                System.out.println("Deleted: " + value);
                return;
            }

            previous = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Value not found");
    }

    // Search
    static void search(int value) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            if (temp.data == value) {
                System.out.println("Found: " + value);
                return;
            }

            temp = temp.next;

        } while (temp != head);

        System.out.println("Not found");
    }

    // Display
    static void display() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;

        } while (temp != head);

        System.out.println("(HEAD)");
    }

    public static void main(String[] args) {

        insertEnd(10);
        insertEnd(20);
        insertEnd(30);

        insertBeginning(5);

        System.out.println("Circular Linked List:");
        display();

        search(20);

        delete(20);

        display();
    }
}
