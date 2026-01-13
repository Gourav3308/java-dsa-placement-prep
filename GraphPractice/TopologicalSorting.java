import java.util.*;
class TopologicalSorting{

static class Edge{

int src;
int dest;

Edge(int s, int d){
this.src=s;
this.dest=d;
}

}

public static void creation(ArrayList<Edge> graph[]){

for(int i=0;i<graph.length;i++){
    graph[i]= new ArrayList<>();
}

graph[1].add(new Edge(1,0));
graph[0].add(new Edge(0,2));
graph[2].add(new Edge(2,3));


}

public static void topSort(ArrayList<Edge> graph[]){

boolean vis[]= new boolean[graph.length];
Stack<Integer>s= new Stack<>();

for(int i=0;i<graph.length;i++){
    if(!vis[i]){
     topSortUtil(graph, i, vis, s);
    }
}

while(!s.isEmpty()){
System.out.print(s.pop()+" ");
}

}

public static void topSortUtil(ArrayList<Edge> graph[], int curr, boolean[] vis, Stack<Integer>s){

vis[curr]= true;

for(int i=0;i<graph[curr].size();i++){
       Edge e = graph[curr].get(i);
   
       if(!vis[e.dest]){
          topSortUtil(graph, e.dest, vis, s);
       }     
}
s.push(curr);
}

public static void main(String[] args){

int v=4;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);
topSort(graph);
}
}