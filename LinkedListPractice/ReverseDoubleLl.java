class ReverseDoubleLl{

public class Node{
int data;
Node next;
Node prev;

public Node(int data){
this.data=data;
this.next=null;
this.prev=null;
}
}

public static Node head;
public static Node tail;
public static int size;


public void addFirst(int data){

Node newNode = new Node(data);
size++;

if(head==null){
  head=tail=newNode;
  return;
 }

newNode.next=head;
head.prev=newNode;
head=newNode;

}

public void addLast(int data){

Node newNode= new Node(data);
size++;

if(head==null){
  head=tail=newNode;
  return;
 }

newNode.next=null;
tail.next=newNode;
newNode.prev=tail;
tail=newNode;


}

public void removeFirst(){

if(head==null){
System.out.print("DoubleLl is empty");
return;
}

if(head==tail){
head= tail=null;
size--;
return;
}

head=head.next;
head.prev=null;
size--;

}

public void removeLast(){

if(head==null){
System.out.print("DoubleLl is empty");
return;
}

if(head==tail){
head= tail=null;
size--;
return;
}

tail=tail.prev;
tail.next=null;
size--;
}


public void print(){

Node temp= head;
while(temp!=null){
    System.out.print(temp.data+"<-->");
    temp=temp.next;
  }
System.out.println("null");
}

public void reverse(){

Node prev=null;
Node curr=head;
Node next;

while(curr!=null){
     next=curr.next;
     curr.next=prev;
     curr.prev=next;
     prev=curr;
     curr=next;
  }

head=prev;
}


public static void main(String[] args){

ReverseDoubleLl dll= new ReverseDoubleLl();
dll.addFirst(3);
dll.addFirst(2);


dll.addFirst(1);
dll.print();
System.out.println(dll.size);
dll.removeFirst();
dll.print();
System.out.println(dll.size);
dll.addLast(4);
dll.print();
System.out.println(dll.size);
dll.addFirst(1);
dll.print();
System.out.println(dll.size);
dll.removeLast();
dll.print();
System.out.println(dll.size);
dll.reverse();
dll.print();
}
}