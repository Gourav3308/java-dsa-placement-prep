class NthEleFromLastLinkedList{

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
public static int size;

public void addFirst(int no){

    Node n1= new Node(no);
    size++;
     if(head == null){
            head = tail = n1;
            return;
        }

    n1.next=head;
    head=n1;   
 }

public void addLast(int no){

   Node n2 = new Node(no);
   size++;
     if(head == null){
            head = tail = n2;
            return;
        }

   tail.next=n2;
   tail=n2;
 }

public void addMid(int idx, int data){

Node newNode = new Node(data);
size++;
if(idx==0){
   addFirst(data);
   return;
 }

Node temp=head;
int i=0;
while(i<idx-1){
    temp=temp.next;
    i++;
  }

newNode.next=temp.next;
temp.next=newNode;

}

public void print(){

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

public void remove(int n){

int si=0;
Node temp=head;
while(temp!=null){
    temp=temp.next;
    si++;
  }


int num = si-n;
int i=1;
Node prev=head;
while(i<num){
    prev=prev.next;
    i++;
}

prev.next=prev.next.next;

}

public static void main(String[] args){

NthEleFromLastLinkedList l1 = new NthEleFromLastLinkedList();
l1.addFirst(2);
l1.addFirst(1);
l1.addLast(3);
l1.addLast(4);
l1.addMid(1,5);

l1.print();
l1.remove(3);
l1.print();
}
}