class LinkedList1{

public class Node{
int data;
Node next;

public Node(int data){
   this.data=data;
   this.next=null;
   }
}

public static Node head;
public static Node tail;

public void addFirst(int no){

    Node n1= new Node(no);

     if(head == null){
            head = tail = n1;
            return;
        }

    n1.next=head;
    head=n1;   
 }

public void addLast(int no){

   Node n2 = new Node(no);

     if(head == null){
            head = tail = n2;
            return;
        }

   tail.next=n2;
   tail=n2;
 }

public static void print(){

if(head==null){
   System.out.println("LinkedList is empty");
}
Node temp= head;
while(temp!=null){
   System.out.print(temp.data+"->");
   temp=temp.next;
 }
System.out.println("null");
}

public static void main(String[] args){

LinkedList l1 = new LinkedList();
l1.print();
l1.addFirst(2);
l1.print();
l1.addFirst(1);
l1.print();
l1.addLast(3);
l1.print();
l1.addLast(4);

l1.print();
}
}