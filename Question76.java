import java.util.Scanner;
class Question76 {
    int stack[] = new int[5];
    int top = -1;
    void push(int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
        } else {
            top++;
            stack[top] = value;
        }
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            System.out.println("Deleted: " + stack[top]);
            top--;
        }
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack Empty");
        } else {
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Question76 s = new Question76();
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