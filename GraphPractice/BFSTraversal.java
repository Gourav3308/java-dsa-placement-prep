import java.util.*;
class BFSTraversal{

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

public static void creation(ArrayList<Edge> graph[]){


for(int i=0;i<graph.length;i++){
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

}

public static void bfsTraversal(ArrayList<Edge> graph[]){

Queue<Integer> q = new LinkedList<>();
boolean visited []= new boolean[graph.length]; 

q.add(0);

while(!q.isEmpty()){
    int curr= q.poll();

    if(!visited[curr]){
        System.out.print(curr+" ");
        visited[curr]= true;
       
        for(int i=0;i<graph[curr].size();i++){
          Edge e = graph[curr].get(i);
          q.add(e.dest);
        }
    }
}

}

public static void main(String[] args){


int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);
bfsTraversal(graph);

}

}