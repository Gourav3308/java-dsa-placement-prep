import java.util.*;
class CheapestFlight{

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

public static void create(ArrayList<Edge> graph[], int [][] flight){

for(int i=0;i<graph.length;i++){
   graph[i]= new ArrayList<>();
}

for(int i=0;i<flight.length;i++){
   int s = flight[i][0];
   int d = flight[i][1];
   int w = flight[i][2];

Edge e = new Edge(s,d,w);

graph[s].add(e);
}

}

static class info{

int node;
int cost;
int stops;

info(int n, int c, int s){
this.node = n;
this.cost=c;
this.stops=s;
}
}

public static int cheapestFlight(int [][] flight, int n, int s, int d , int k){

@SuppressWarnings("unchecked")
ArrayList<Edge> graph[] = new ArrayList[n];
create(graph, flight);

int dis[]= new int[n];

for(int i=0;i<dis.length;i++){
  if(i!=s){
   dis[i]= Integer.MAX_VALUE;
  }
}

Queue<info> q = new LinkedList<>();

q.add(new info(s,0,0));

while(!q.isEmpty()){
   info curr = q.poll();

   if(curr.stops>k){
    break;
   }
  
   for(int i=0;i<graph[curr.node].size();i++){
    Edge e = graph[curr.node].get(i);

     int u = e.src;
     int v= e.dest;
     int co= e.wt;

     if(curr.cost+co<dis[v] && curr.stops<=k){
         dis[v]= curr.cost+co;

     q.add(new info(v, dis[v], curr.stops + 1));

      }
   }
   
}

if(dis[d]==Integer.MAX_VALUE){
   return -1;
}
else{
    return dis[d];
}

}
public static void main(String[] args){

int n=4;
int [][] flight={{0,1,100}, {1,2,100},{2,0,100}, {1,3,600}, {2,3,200}};

System.out.println(cheapestFlight(flight, n,0,3,1));
}

}