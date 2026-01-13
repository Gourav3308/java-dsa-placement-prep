class MergeSort{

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

public void addLast(int data){

Node newNode = new Node(data);
size++;

if(head==null){
head=tail=newNode;
return;
}

tail.next=newNode;
tail=newNode;

}

public void print(){

Node temp= head;
while(temp!=null){
   System.out.print(temp.data+"->");
   temp=temp.next;
 }
System.out.println("null");
}

public Node findMid(Node head){

Node slow= head;
Node fast= head;
Node prev=null;

while(fast!=null && fast.next!=null){
   prev=slow;
   fast= fast.next.next;
   slow=slow.next;
 }
return prev;
}

public Node sort(Node head){

if (head == null || head.next == null) 
return head;

Node mid = findMid(head);
Node righthead=mid.next;
mid.next=null;
Node left=sort(head);
Node right=sort(righthead);

return merge(left, right);
}

public Node merge(Node left, Node right){
  
Node merged = new Node(-1);
Node temp=merged;

while(left!=null && right!=null){
   if(left.data<=right.data){
     temp.next=left;
     left=left.next;
    }
    else{
      temp.next=right;
      right=right.next;
     }
 temp=temp.next;
 }

if(left!=null){
    temp.next=left;
   }
else{
   temp.next=right;
   }

return merged.next;
}

public static void main(String[] args){
MergeSort ll = new MergeSort();
ll.addLast(1);
ll.addLast(5);
ll.addLast(4);
ll.addLast(2);
ll.addLast(3);
ll.print();
head=ll.sort(ll.head);
ll.print();
}
}