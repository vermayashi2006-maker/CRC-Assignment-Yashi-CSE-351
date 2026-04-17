import java.util.Scanner;

class Question77 {

    int queue[] = new int[5];
    int front = -1;
    int rear = -1;

    void insert(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue Overflow");
        } else {
            if (front == -1)
                front = 0;

            rear++;
            queue[rear] = value;
        }
    }

    void delete() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted: " + queue[front]);
            front++;
        }
    }

    void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue Empty");
        } else {
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in); 

        Question77 q = new Question77();

        System.out.println("Enter 3 elements:");
        q.insert(sc.nextInt());
        q.insert(sc.nextInt());
        q.insert(sc.nextInt());

        System.out.println("Queue:");
        q.display();

        System.out.println("Deleting element:");
        q.delete();

        System.out.println("Queue after deletion:");
        q.display();
    }
}