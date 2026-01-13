import java.util.*;
class DijkstraAlgo{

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

graph[1].add(new Edge(1, 3, 1));

graph[3].add(new Edge(3, 4, 3));

}

static class Pair implements Comparable<Pair>{
int node;
int dst;

Pair(int n, int d){
this.node=n;
this.dst=d;
}

@Override
public int compareTo(Pair p2){
  return this.dst-p2.dst;
}

}

public static void dijkstraAlgo(ArrayList<Edge> graph[], int s,int v){

PriorityQueue<Pair> pq= new PriorityQueue<>();

boolean[] vis= new boolean[v];

int dis[]= new int[v];
dis[s] = 0;

for(int i=0;i<v;i++){
   if(i!=s){
      dis[i]=Integer.MAX_VALUE;
    } 
}

pq.add(new Pair(s,0));

while(!pq.isEmpty()){

   Pair curr= pq.poll();

   if(!vis[curr.node]){
     vis[curr.node]= true;
  
   for(int i=0;i<graph[curr.node].size();i++){
       Edge e = graph[curr.node].get(i);

       int source= e.src;
       int desti= e.dest;

       if(dis[source] != Integer.MAX_VALUE &&  dis[source] + e.wt < dis[desti] ){
          dis[desti]= dis[source]+e.wt;
          pq.add(new Pair(desti,dis[desti]));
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
dijkstraAlgo(graph,0,v);
}
}