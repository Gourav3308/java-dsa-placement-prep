import java.util.*;
class CycleDetectionUndirectedGraph{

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

    graph[0].add(new Edge(0,2,1));
    graph[2].add(new Edge(2,0,1));

    // 1 -- 2
    //graph[1].add(new Edge(1,2,6));
    //graph[2].add(new Edge(2,1,6));

    // 1 -- 3
    graph[1].add(new Edge(1,3,8));
    graph[3].add(new Edge(3,1,8));

    // 1 -- 0
    graph[1].add(new Edge(1,0,3));
    graph[0].add(new Edge(0,1,3));

    // 3 -- 4
    graph[3].add(new Edge(3,4,9));
    graph[4].add(new Edge(4,3,9));

    // 3 -- 2
    graph[3].add(new Edge(3,2,10));
    graph[2].add(new Edge(2,3,10));

}

public static boolean cycle(ArrayList<Edge> graph[], boolean [] vis, int curr, int par){

vis[curr]=true;

for(int i=0;i<graph[curr].size();i++){
      Edge e= graph[curr].get(i);

      if(vis[e.dest] && e.dest!=par){
        return true;
      }

      else if(!vis[e.dest]){
           
          if(cycle(graph, vis, e.dest, curr)){
            return true;
          }
           
      }
}

return false;

} 

public static void main(String[] args){

int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);

boolean[] visited = new boolean[v];
System.out.println(cycle(graph, visited,0,-1));

}

}