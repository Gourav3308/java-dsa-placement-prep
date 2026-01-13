import java.util.*;
class HasPath{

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

graph[0].add(new Edge(0, 2, 1));


graph[1].add(new Edge(1,2,6));
graph[1].add(new Edge(1,3,8));
graph[1].add(new Edge(1,0,3));

graph[2].add(new Edge(2,1,4));

graph[3].add(new Edge(3,4,9));
graph[3].add(new Edge(3,2,10));

graph[4].add(new Edge(4,3,9));

}

public static boolean hasPath(ArrayList<Edge> graph[], int src, int des, boolean[] vis){

if(src==des){
 return true;
}

vis[src]= true;

for(int i=0;i<graph[src].size();i++){
   Edge e = graph[src].get(i);

   if(!vis[e.dest] && hasPath(graph, e.dest, des, vis)){
   return true;
   }
}
return false;
}
 

public static void main(String[] args){


int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);

System.out.println(hasPath(graph,4,0, new boolean[v]));

}

}