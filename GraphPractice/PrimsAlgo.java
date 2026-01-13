import java.util.*;
class PrimsAlgo{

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

        graph[0].add(new Edge(0, 1, 1));
        graph[1].add(new Edge(1, 0, 1));

        graph[0].add(new Edge(0, 2, 2));
        graph[2].add(new Edge(2, 0, 2));

        graph[1].add(new Edge(1, 2, 3));
        graph[2].add(new Edge(2, 1, 3));

        graph[1].add(new Edge(1, 3, 4));
        graph[3].add(new Edge(3, 1, 4));

        graph[2].add(new Edge(2, 3, 5));
        graph[3].add(new Edge(3, 2, 5));

        graph[3].add(new Edge(3, 4, 6));
        graph[4].add(new Edge(4, 3, 6));

}

static class Pair implements Comparable<Pair>{

int node;
int cost;

Pair(int n, int c){
  this.node=n;
  this.cost=c;
}

@Override
public int compareTo(Pair p2){
 return this.cost-p2.cost;
}

}

public static void prism(ArrayList<Edge> graph[], int v){

PriorityQueue<Pair> pq = new PriorityQueue<>();

boolean vis[]= new boolean[v]; 
int msccost=0;

pq.add(new Pair(0,0));

while(!pq.isEmpty()){
    Pair curr = pq.poll();
    
    if(!vis[curr.node]){
         vis[curr.node]= true;
         msccost=msccost+curr.cost;
    }
  
    for(int i=0;i<graph[curr.node].size();i++){
        Edge e = graph[curr.node].get(i);

        if(!vis[e.dest]){
           pq.add(new Pair(e.dest, e.wt));
         }
    }
}

System.out.print("MST cost is "+ msccost);

}

public static void main(String[] args){

int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];
creation(graph);
prism(graph,v);
}

}