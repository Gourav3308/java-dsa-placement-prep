import java.util.*;
class JavaCollection {
    public static void main(String[] args){

        LinkedList<Integer> l1 = new LinkedList<>();

        l1.addLast(2);
        l1.addLast(3);
        l1.addFirst(1);

        System.out.print(l1);
        l1.removeLast();
        l1.removeFirst();
         System.out.print(l1);
    }
}
