import java.util.*;
class CreationGraph{

static class Edge{

int src;
int dest;
int wt;

Edge(int s, int d, int w){
this.src=s;
this.dest=d;
this.wt=w;
}

}

public static void main(String[] args){

int v=5;

@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];



for(int i=0;i<v;i++){
graph[i]= new ArrayList<>();
}

graph[0].add(new Edge(0,1,3));

graph[1].add(new Edge(1,2,6));
graph[1].add(new Edge(1,3,8));
graph[1].add(new Edge(1,0,3));

graph[2].add(new Edge(2,1,4));

graph[3].add(new Edge(3,4,9));
graph[3].add(new Edge(3,2,10));

graph[4].add(new Edge(4,3,9));


for(int i=0;i<graph[1].size();i++){
    Edge e = graph[1].get(i);
    System.out.print(e.dest+" ");
}

}

}