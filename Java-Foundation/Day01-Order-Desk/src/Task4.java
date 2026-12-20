import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// Namma own Stack (Last In First Out)
class MyStack {
    int[] data;
    int top;

    MyStack(int capacity) {
        data = new int[capacity];
        top = -1;
    }

    void push(int x) {
        if (top == data.length - 1) {
            System.out.println("Stack full");
            return;
        }
        top++;
        data[top] = x;
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack empty");
            return -1;
        }
        int x = data[top];
        top--;
        return x;
    }

    boolean isEmpty() {
        return top == -1;
    }
}

// Namma own Queue (First In First Out)
class MyQueue {
    int[] data;
    int front;
    int rear;

    MyQueue(int capacity) {
        data = new int[capacity];
        front = 0;
        rear = 0;
    }

    void enqueue(int x) {
        if (rear == data.length) {
            System.out.println("Queue full");
            return;
        }
        data[rear] = x;
        rear++;
    }

    int dequeue() {
        if (front == rear) {
            System.out.println("Queue empty");
            return -1;
        }
        int x = data[front];
        front++;
        return x;
    }

    boolean isEmpty() {
        return front == rear;
    }
}

// Task 4: Undo (Stack) and Dispatch line (Queue)
public class Task4 {
    public static void main(String[] args) {

        // ---------- Undo last order edit (Stack) ----------
        System.out.println("=== Undo demo using MyStack ===");
        MyStack undo = new MyStack(100);
        int amount = 500;
        System.out.println("Order amount: " + amount);

        undo.push(amount);        // edit panra munnadi old value save
        amount = 700;
        System.out.println("Edited to " + amount);

        undo.push(amount);
        amount = 900;
        System.out.println("Edited to " + amount);

        amount = undo.pop();
        System.out.println("Undo -> " + amount);
        amount = undo.pop();
        System.out.println("Undo -> " + amount);
        System.out.println();

        // ---------- Dispatch line (Queue) ----------
        System.out.println("=== Dispatch line using MyQueue ===");
        MyQueue dispatch = new MyQueue(100);
        dispatch.enqueue(101);
        dispatch.enqueue(102);
        dispatch.enqueue(103);
        System.out.println("Orders added: 101, 102, 103");
        while (!dispatch.isEmpty()) {
            System.out.println("Dispatching order " + dispatch.dequeue());
        }
        System.out.println();

        // ---------- Own vs built-in time compare ----------
        int n = 100000;

        long start = System.nanoTime();
        MyStack s1 = new MyStack(n);
        for (int i = 0; i < n; i++) { s1.push(i); }
        for (int i = 0; i < n; i++) { s1.pop(); }
        long myStackTime = System.nanoTime() - start;

        start = System.nanoTime();
        Stack<Integer> s2 = new Stack<Integer>();
        for (int i = 0; i < n; i++) { s2.push(i); }
        for (int i = 0; i < n; i++) { s2.pop(); }
        long builtInStackTime = System.nanoTime() - start;

        start = System.nanoTime();
        MyQueue q1 = new MyQueue(n);
        for (int i = 0; i < n; i++) { q1.enqueue(i); }
        for (int i = 0; i < n; i++) { q1.dequeue(); }
        long myQueueTime = System.nanoTime() - start;

        start = System.nanoTime();
        Queue<Integer> q2 = new LinkedList<Integer>();
        for (int i = 0; i < n; i++) { q2.add(i); }
        for (int i = 0; i < n; i++) { q2.remove(); }
        long builtInQueueTime = System.nanoTime() - start;

        System.out.println("=== 100,000 push/pop and enqueue/dequeue ===");
        System.out.println("MyStack        : " + myStackTime / 1000000.0 + " ms");
        System.out.println("Built-in Stack : " + builtInStackTime / 1000000.0 + " ms");
        System.out.println("MyQueue        : " + myQueueTime / 1000000.0 + " ms");
        System.out.println("Built-in Queue : " + builtInQueueTime / 1000000.0 + " ms");
    }
}
