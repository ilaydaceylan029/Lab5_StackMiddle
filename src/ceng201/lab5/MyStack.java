package ceng201.lab5;

public class MyStack {
    Node head;    // top
    Node middle;  // middle pointer
    int size;

    public MyStack() {
        head = null;
        middle = null;
        size = 0;
    }

    // PUSH: add to head
    public void push(int data) {
        Node newNode = new Node(data);

        newNode.next = head;
        if (head != null) head.prev = newNode;
        head = newNode;

        size++;

        if (size == 1) {
            middle = newNode;
        } else if (size % 2 != 0) {
            // size became odd -> move middle backward
            middle = middle.prev;
        }
    }

    // POP: remove head
    public int pop() {
        if (size == 0) return -1;

        int val = head.data;

        head = head.next;
        if (head != null) head.prev = null;

        size--;

        if (size == 0) {
            middle = null;
        } else if (size % 2 == 0) {
            // size became even -> move middle forward
            middle = middle.next;
        }

        return val;
    }

    // DELETE MIDDLE in O(1)
    public int deleteMiddle() {
        if (size == 0) return -1;

        int val = middle.data;

        Node prevNode = middle.prev;
        Node nextNode = middle.next;

        if (prevNode != null) prevNode.next = nextNode;
        if (nextNode != null) nextNode.prev = prevNode;

        // if middle was head, update head
        if (middle == head) head = nextNode;

        size--;

        if (size == 0) {
            middle = null;
        } else {
            // slide rule:
            // if size becomes even after deletion -> middle = next
            // else -> middle = prev
            if (size % 2 == 0) middle = nextNode;
            else middle = prevNode;
        }

        return val;
    }

    public void printList() {
        Node current = head;
        System.out.print("Stack, Size: " + size + ": ");

        if (current == null) {
            System.out.println("EMPTY");
            return;
        }

        while (current != null) {
            System.out.print(current.data);
            if (current == middle) System.out.print(" (Middle)");
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}
