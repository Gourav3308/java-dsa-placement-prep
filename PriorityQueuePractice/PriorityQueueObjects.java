import java.util.*;

class PriorityQueueObjects{

static class Student implements Comparable<Student>{
String name;
int rank;

Student(String name,int rank){
this.name=name;
this.rank=rank;
}

@Override
public int compareTo(Student s2){
return this.rank-s2.rank;
}

}
public static void main(String[] args){

PriorityQueue<Student> pq= new PriorityQueue<>();

pq.add(new Student("Gourav", 100));
pq.add(new Student("Sonu", 120));
pq.add(new Student("Mohan", 10));


while(!pq.isEmpty()){
System.out.println(pq.peek().name+" ->"+pq.peek().rank);
pq.remove();
}


}
}