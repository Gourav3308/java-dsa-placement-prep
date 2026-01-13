import java.util.*;
class BFSDFSTraversalHelper{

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

public static void bfs(ArrayList<Edge> graph[]){

boolean visited []= new boolean[graph.length]; 

for(int i=0;i<graph.length;i++){
     if(!visited[i]){
      bfsUtil(graph, visited,i);
     }
}

}

public static void bfsUtil(ArrayList<Edge> graph[], boolean[] visited, int start){

Queue<Integer> q = new LinkedList<>();

q.add(start);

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


public static void dfs(ArrayList<Edge> graph[]){

boolean[] visited = new boolean[graph.length];

for(int i=0;i<graph.length;i++){
      if(!visited[i]){
        dfsUtil(graph, i, visited);
      }
}
 
}

public static void dfsUtil(ArrayList<Edge> graph[], int curr, boolean[] visited ){

System.out.print(curr+" ");
visited[curr]= true;

for(int i=0;i<graph[curr].size();i++){
     Edge e = graph[curr].get(i);
      if(!visited[e.dest]){
        dfsUtil(graph, e.dest, visited);
     }
}

}
public static void main(String[] args){


int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);
dfs(graph);
bfs(graph);

}

}