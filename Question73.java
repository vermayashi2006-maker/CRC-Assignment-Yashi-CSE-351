import java.util.Scanner;
class Node {
    int data;
    Node next;
}
class Question73 {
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
    void delete(int value) {
        if (head == null)
            return;
        if (head.data == value) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.data != value)
            temp = temp.next;
        if (temp.next != null)
            temp.next = temp.next.next;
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
        Question73 list = new Question73();
        System.out.println("Enter 3 elements:");
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        System.out.println("Linked List:");
        list.display();
        System.out.println("Enter element to delete:");
        list.delete(sc.nextInt());
        System.out.println("After Deletion:");
        list.display();
    }
}