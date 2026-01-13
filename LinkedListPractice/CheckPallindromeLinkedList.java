class CheckPallindromeLinkedList{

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

public Node findMid(Node head){

Node fast=head;
Node slow=head;

while(fast!=null && fast.next!=null){
   fast=fast.next.next;
   slow=slow.next;
 }

return slow;
}

public boolean checkPallindrome(){

Node mid=findMid(head);

Node prev=null;
Node curr=mid;
Node next;

while(curr!=null){
    next=curr.next;
    curr.next=prev;
    prev=curr;
    curr=next;
  }

Node right=prev;
Node left=head;

while(right!=null){
    if(right.data!=left.data){
        return false;
    }
     else{
         left=left.next;
         right=right.next;
       }
  }

return true;
} 

public static void main(String[] args){

CheckPallindromeLinkedList l1 = new CheckPallindromeLinkedList();
l1.addFirst(3);
l1.addFirst(1);
l1.addLast(2);
l1.addLast(1);
l1.addMid(1,2);

l1.print();
System.out.println(l1.checkPallindrome());
}
}