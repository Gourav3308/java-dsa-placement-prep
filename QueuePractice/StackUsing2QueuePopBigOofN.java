import java.util.*;
class StackUsing2QueuePopBigOofN{

static class Stack{

Queue<Integer> q1= new LinkedList<>();
Queue<Integer> q2= new LinkedList<>();

public boolean Empty(){
 return q1.isEmpty() && q2.isEmpty();
}
 
public void push(int data){

if(!q1.isEmpty()){
  q1.add(data);
}
else{
  q2.add(data);
  }
}

public int pop(){

if(q1.isEmpty() && q2.isEmpty()){
  System.out.println("Queue is Empty ");
  return -1;
}

int top=-1;

if(!q1.isEmpty()){
    
   while(!q1.isEmpty()){
      top = q1.peek();
      q1.remove();

      if(q1.isEmpty()){
       break;
      }
     else{
       q2.add(top);
      }

     }
    
  }

else{

     while(!q2.isEmpty()){
      top = q2.peek();
      q2.remove();
      
     if(q2.isEmpty()){
       break;
      }
     else{
       q1.add(top);
      }

     }

  }

return top;
}

public int peek(){

if(q1.isEmpty() && q2.isEmpty()){
  System.out.println("Queue is Empty ");
  return -1;
}

int top=-1;

if(!q1.isEmpty()){
    
   while(!q1.isEmpty()){
      top = q1.peek();
      q1.remove();
      q2.add(top);
     }
  }

else{

     while(!q2.isEmpty()){
      top = q2.peek();
      q2.remove();
      q1.add(top);
     }

  }

return top;

 }

}
public static void main(String[] args){

Stack s= new Stack();
s.push(1);
s.push(2);
s.push(3);

while(!s.Empty()){
   System.out.println(s.peek());
   s.pop();
  }
}
}