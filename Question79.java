import java.util.Scanner;

class Question79 {

    char stack[] = new char[50];
    int top = -1;

    void push(char c) {
        stack[++top] = c;
    }

    char pop() {
        return stack[top--];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isBalanced(String exp) {

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {

                if (isEmpty())
                    return false;

                char temp = pop();

                if ((ch == ')' && temp != '(') ||
                    (ch == '}' && temp != '{') ||
                    (ch == ']' && temp != '[')) {
                    return false;
                }
            }
        }

        return isEmpty();
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in); 

        Question79 obj = new Question79();

        System.out.println("Enter expression:");
        String exp = sc.nextLine();

        if (obj.isBalanced(exp))
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");
    }
}