import java.util.*;
class StackUsing2Queue{

Queue<Integer> q1= new LinkedList<>();
Queue<Integer> q2= new LinkedList<>();

public void push(int data){

while(!q1.isEmpty()){
    q2.add(q1.peek());
    q1.remove();
  }

q1.add(data);

while(!q2.isEmpty()){
    q1.add(q2.peek());
    q2.remove();
   }
}

public int pop(){

if(q1.isEmpty()){
    System.out.println("Stack is empty");
    return -1;
    }

return q1.remove();
}

public boolean Empty(){
    return q1.isEmpty();
   }

public int peek(){

 if (q1.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

   return q1.peek();
}

public static void main(String[] args){

StackUsing2Queue q= new StackUsing2Queue();
q.push(1);
q.push(2);
q.push(3);

while(!q.Empty()){
     System.out.println(q.peek());
     q.pop();
   }
}
}