import javax.swing.*;

class Stack {
    int[] arr;
    int top = -1;

    Stack(int size) {
        arr = new int[size];
    }

    void push(int data) {
        if (top == arr.length - 1) {
            JOptionPane.showMessageDialog(null, "Stack Overflow");
            return;
        }
        arr[++top] = data;
    }

    void pop() {
        if (top == -1) {
            JOptionPane.showMessageDialog(null, "Stack Underflow");
            return;
        }
        JOptionPane.showMessageDialog(null,
                "Popped Element: " + arr[top--]);
    }

    void display() {
        if (top == -1) {
            JOptionPane.showMessageDialog(null, "Stack is Empty");
            return;
        }

        String s = "Stack Elements:\n";
        for (int i = top; i >= 0; i--) {
            s += arr[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, s);
    }
}

public class StackSwing {
    public static void main(String[] args) {

        int size = Integer.parseInt(
                JOptionPane.showInputDialog("Enter Stack Size"));

        Stack st = new Stack(size);

        while (true) {
            String choice = JOptionPane.showInputDialog(
                    "1. Push\n2. Pop\n3. Display\n4. Exit\n\nEnter Choice");

            int ch = Integer.parseInt(choice);

            switch (ch) {
                case 1:
                    int data = Integer.parseInt(
                            JOptionPane.showInputDialog("Enter Element"));
                    st.push(data);
                    break;

                case 2:
                    st.pop();
                    break;

                case 3:
                    st.display();
                    break;

                case 4:
                    System.exit(0);

                default:
                    JOptionPane.showMessageDialog(null, "Invalid Choice");
            }
        }
    }
}