import java.util.Scanner;
class Node {
    int data;
    Node next;
}
class Question74 {
    Node head = null;
    void insert(int value) {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = null;
        if (head == null)
            head = newNode;
        else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }
    }
    void reverse() {
        Node prev = null;
        Node current = head;
        Node next;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Question74 list = new Question74();
        System.out.println("Enter 3 elements:");
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        System.out.println("Original Linked List:");
        list.display();
        list.reverse();
        System.out.println("Reversed Linked List:");
        list.display();
    }
}