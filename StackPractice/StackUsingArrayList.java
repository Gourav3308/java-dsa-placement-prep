import java.util.*;

class StackUsingArrayList {

    static class Stack {
        ArrayList<Integer> ll = new ArrayList<>(); // NOT static

        public boolean isEmpty() {
            return ll.size() == 0;
        }

        public void push(int data) {
            ll.add(data);
        }

        public int pop() {
            if (isEmpty()) return -1;
            return ll.remove(ll.size() - 1);
        }

        public int peek() {
            if (isEmpty()) return -1;
            return ll.get(ll.size() - 1);
        }
    }

    public static void main(String[] args) {
        Stack s1 = new Stack();
        Stack s2 = new Stack();

        s1.push(1);
        s1.push(2);

        s2.push(10);
        s2.push(20);

        System.out.println(s1.pop()); // 2
        System.out.println(s2.pop()); // 20
    }
}
