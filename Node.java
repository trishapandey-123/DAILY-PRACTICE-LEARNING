class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListDemo {
    private Node head;

    // Insert a new node at the end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Insert a new node at the beginning
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Delete the first occurrence of a given key
    public void deleteByValue(int key) {
        if (head == null) return;

        // If head node itself holds the key
        if (head.data == key) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != key) {
            current = current.next;
        }

        // Unlink the node if key was found
        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // Search for a value in the list
    public boolean search(int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key) return true;
            current = current.next;
        }
        return false;
    }

    // Print the entire linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListDemo list = new LinkedListDemo();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBeginning(5);

        System.out.print("Initial List: ");
        list.display(); // 5 -> 10 -> 20 -> 30 -> null

        list.deleteByValue(20);
        System.out.print("After deleting 20: ");
        list.display(); // 5 -> 10 -> 30 -> null

        System.out.println("Contains 30? " + list.search(30)); // true
        System.out.println("Contains 99? " + list.search(99)); // false
    }
}
