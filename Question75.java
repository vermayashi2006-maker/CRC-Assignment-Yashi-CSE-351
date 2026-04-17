import java.util.Scanner;
class Node {
    int data;
    Node prev;
    Node next;}
class Question75 {
    Node head = null;
    void insert(int value) {
        Node newNode = new Node();
        newNode.data = value;
        newNode.prev = null;
        newNode.next = null;
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
        }
    }
    void display() {
        Node temp = head;
       System.out.println("Forward Traversal:");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); 
        Question75 list = new Question75();
        System.out.println("Enter 3 elements:");
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        list.insert(sc.nextInt());
        list.display();
    }
} 