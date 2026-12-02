class DNode {
    int data;
    DNode prev;
    DNode next;

    DNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class DoublyLinkedListDemo {
    private DNode head;
    private DNode tail;

    // Insert a new node at the end in O(1) time
    public void insertAtEnd(int data) {
        DNode newNode = new DNode(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // Insert a new node at the beginning in O(1) time
    public void insertAtBeginning(int data) {
        DNode newNode = new DNode(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Delete the first occurrence of a given key
    public void deleteByValue(int key) {
        DNode current = head;

        while (current != null && current.data != key) {
            current = current.next;
        }

        if (current == null) return; // Key not found

        // Update head if deleting the first node
        if (current == head) {
            head = current.next;
        }
        // Update tail if deleting the last node
        if (current == tail) {
            tail = current.prev;
        }
        // Re-link adjacent nodes
        if (current.prev != null) {
            current.prev.next = current.next;
        }
        if (current.next != null) {
            current.next.prev = current.prev;
        }
    }

    // Traverse from head to tail
    public void displayForward() {
        DNode current = head;
        System.out.print("Forward:  null <-> ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Traverse from tail to head
    public void displayBackward() {
        DNode current = tail;
        System.out.print("Backward: null <-> ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoublyLinkedListDemo list = new DoublyLinkedListDemo();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBeginning(5);

        list.displayForward();  // Forward:  null <-> 5 <-> 10 <-> 20 <-> 30 <-> null
        list.displayBackward(); // Backward: null <-> 30 <-> 20 <-> 10 <-> 5 <-> null

        list.deleteByValue(20);
        System.out.println("\nAfter deleting 20:");
        list.displayForward();  // Forward:  null <-> 5 <-> 10 <-> 30 <-> null
    }
}
