import java.util.*;
class QueueUsing2Stack{

Stack<Integer> s1= new Stack<>();
Stack<Integer> s2= new Stack<>();

public void add(int data){

while(!s1.isEmpty()){
    s2.push(s1.peek());
    s1.pop();
  }

s1.push(data);

while(!s2.isEmpty()){
    s1.push(s2.peek());
    s2.pop();
}
}

public int remove(){

if(s1.isEmpty()){
  System.out.println("Queue is empty");
  return -1;
  }

int val = s1.peek();
s1.pop();
return val;
}

public boolean Empty(){
return s1.isEmpty();
} 

public int front(){

if(s1.isEmpty()){
  System.out.println("Queue is empty");
  return -1;
  }

return s1.peek();
}

public static void main(String[] args){

QueueUsing2Stack q = new QueueUsing2Stack();
q.add(1);
q.add(2);
q.add(3);

while(!q.Empty()){
   System.out.println(q.front());
   q.remove();
}

}
}