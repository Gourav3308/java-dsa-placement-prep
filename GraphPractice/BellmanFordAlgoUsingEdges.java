import java.util.*;
class BellmanFordAlgoUsingEdges{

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

public static void creation(ArrayList<Edge> graph){


        graph.add(new Edge(0, 1, 4));
        graph.add(new Edge(0, 2, 1));

        graph.add(new Edge(2, 1, 2));
        graph.add(new Edge(2, 3, 5));

        graph.add(new Edge(1, 3, -2)); 
        graph.add(new Edge(3, 4, 3));

}

public static void bellmanFord(ArrayList<Edge> graph,int V, int s){

int dis[]= new int[V];

dis[s]=0;
for(int i=0;i<V;i++){
    if(i!=s){
      dis[i]=Integer.MAX_VALUE;
    }
}

for(int i=0;i<V-1;i++){
        
          for(int j=0;j<graph.size();j++){
               Edge e = graph.get(j);

               int u = e.src;
               int v = e.dest;
               int w= e.wt;

               if(dis[u]!=Integer.MAX_VALUE && dis[u]+ w < dis[v]){
                    dis[v]= dis[u]+w;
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
ArrayList<Edge> graph= new ArrayList<>();
creation(graph);
bellmanFord(graph,v,0);
}
}