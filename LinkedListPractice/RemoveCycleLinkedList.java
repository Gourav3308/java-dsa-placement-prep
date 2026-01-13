class RemoveCycleLinkedList{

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

public boolean isCycle(){

Node slow=head;
Node fast=head;

while(fast!=null && fast.next!=null){

 fast=fast.next.next;
 slow=slow.next;     

if(slow==fast){
       return true;
    }
   
  }
return false;
}

public void removeCycle(){

Node slow=head;
Node fast=head;


while(fast!=null && fast.next!=null){
 fast=fast.next.next;
 slow=slow.next;     

if(slow==fast){
       break;
    }
}

slow=head;

Node prev=null;
while(slow!=fast){
    prev=fast;
    slow=slow.next;
    fast=fast.next;
 }

prev.next=null;
}

public static void main(String[] args){

RemoveCycleLinkedList l1 = new RemoveCycleLinkedList();

  head = l1.new Node(1);
  head.next = l1.new Node(2);
  head.next.next = l1.new Node(3);
  head.next.next.next = l1.new Node(1);
  head.next.next.next.next = head.next;

System.out.println(l1.isCycle());
l1.removeCycle();
System.out.println(l1.isCycle());
}
}