import java.util.*;
class DequePractice{

public static void main(String[] args){

Deque<Integer> dq = new LinkedList<>();

dq.addFirst(1);
dq.addFirst(2);
dq.addFirst(3);
dq.addLast(4);
System.out.println(dq);
dq.removeFirst();
System.out.println(dq);
dq.removeLast();
System.out.println(dq);
}
}