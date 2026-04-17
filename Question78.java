import java.util.Scanner;

class Node {
    int data;
    Node next;
}

class Question78 {

    Node top = null;

    void push(int value) {
        Node newNode = new Node();
        newNode.data = value;
        newNode.next = top;
        top = newNode;
    }

    void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Deleted: " + top.data);
            top = top.next;
        }
    }

    void display() {
        if (top == null) {
            System.out.println("Stack Empty");
        } else {
            Node temp = top;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);  

        Question78 s = new Question78();

        System.out.println("Enter 3 elements:");
        s.push(sc.nextInt());
        s.push(sc.nextInt());
        s.push(sc.nextInt());

        System.out.println("Stack:");
        s.display();

        System.out.println("Popping element:");
        s.pop();

        System.out.println("Stack after pop:");
        s.display();
    }
}