import java.util.*;

class QueueUsing2StackPopBigOofN {

    public static class Queue {

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        public boolean Empty() {
            return s1.isEmpty() && s2.isEmpty();
        }

        // ENQUEUE → always push into s1
        public void add(int data) {
            s1.push(data);
        }

        // DEQUEUE → O(N)
        public int remove() {
            if (Empty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int front = -1;

            while (!s1.isEmpty()) {
                front = s1.pop();
                if (!s1.isEmpty()) {
                    s2.push(front);
                }
            }

            // restore elements
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return front;
        }

        // PEEK → O(N)
        public int front() {
            if (Empty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int front = -1;

            while (!s1.isEmpty()) {
                front = s1.pop();
                s2.push(front);
            }

            // restore back to s1
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return front;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.Empty()) {
            System.out.println(q.front());
            q.remove();
        }
    }
}
