public class Stack {
    private Node top;
    private int count;

    public Stack() {
        this.top = null;
        this.count = 0;
    }

    public void push(int data) {
        pushSilent(data);
        System.out.println(data + " inserted");
    }

    public void pushSilent(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int popped = popSilent();
        System.out.println(popped + " removed");
        return popped;
    }

    public int popSilent() {
        if (isEmpty()) {
            return -1;
        }
        int popped = top.data;
        top = top.next;
        count--;
        return popped;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public int findMiddle() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        Node slow = top;
        Node fast = top;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }
}