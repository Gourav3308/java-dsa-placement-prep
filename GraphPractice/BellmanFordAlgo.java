import java.util.*;
class BellmanFordAlgo{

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

        graph[0].add(new Edge(0, 1, 4));
        graph[0].add(new Edge(0, 2, 1));

        graph[2].add(new Edge(2, 1, 2));
        graph[2].add(new Edge(2, 3, 5));

        graph[1].add(new Edge(1, 3, -2)); 
        graph[3].add(new Edge(3, 4, 3));

}

public static void bellmanFord(ArrayList<Edge> graph[], int s){

int dis[]= new int[graph.length];

int V= graph.length;

dis[s]=0;
for(int i=0;i<dis.length;i++){
    if(i!=s){
      dis[i]=Integer.MAX_VALUE;
    }
}

for(int i=0;i<V-1;i++){
        
       for(int j=0;j<V;j++){
            
           for(int k=0;k<graph[j].size();k++){
               Edge e = graph[j].get(k);

               int u = e.src;
               int v = e.dest;
               int w= e.wt;

               if(dis[u]!=Integer.MAX_VALUE && dis[u]+ w < dis[v]){
                    dis[v]= dis[u]+w;
                }
            }
        }
  }

for(int i : dis){
  System.out.print(i+" ");
}

}


public static void main(String[] args){

int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];
creation(graph);
bellmanFord(graph,0);
}
}