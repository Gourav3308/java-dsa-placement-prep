import java.util.*;
class KruskalsAlgo{

static class Edge implements Comparable<Edge>{
int src;
int dest;
int wt;

Edge(int s, int d, int w){
this.src=s;
this.dest=d;
this.wt=w;
}

@Override
public int compareTo(Edge e2){
return this.wt-e2.wt;
}

}

public static void creation(ArrayList<Edge> edges){

edges.add(new Edge(0,1,10));
edges.add(new Edge(0,2,15));
edges.add(new Edge(0,3,30));
edges.add(new Edge(1,3,40));
edges.add(new Edge(2,3,50));

}

static int n=5;
static int[] par= new int[n];
static int[] rank= new int[n];

public static void init(){
for(int i=0;i<par.length;i++){
  par[i]=i;
}

}

public static int find(int x){

if(x==par[x]){
return x;
}

return par[x]= find(par[x]);
}

public static void union(int a, int b){

int parA= find(a);
int parB= find(b);

if(rank[parA]==rank[parB]){
par[parA]=parB;
rank[parB]++;
}
else if(rank[parA]< rank[parB]){
par[parA]=parB;
}
else{
par[parB]= parA;
}

}

public static int kruskals(ArrayList<Edge> edge){

init();

Collections.sort(edge);
int cost=0;

for(int i=0;i<edge.size();i++){
 Edge e = edge.get(i);

  int parA= find(e.src);
  int parB = find(e.dest);
 
  if(parA!=parB){
     union(e.src, e.dest);
     cost=cost+e.wt;
  }

}

return cost;
}

public static void main(String[] args){

ArrayList<Edge> ed= new ArrayList<>();

creation(ed);
System.out.println(kruskals(ed));

}
}