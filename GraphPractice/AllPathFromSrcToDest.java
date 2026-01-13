import java.util.*;
class AllPathFromSrcToDest{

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

graph[0].add(new Edge(0,2));
graph[1].add(new Edge(1,2));
graph[1].add(new Edge(1,3));
graph[2].add(new Edge(2,4));
graph[2].add(new Edge(2,3));
graph[3].add(new Edge(3,4));
}


public static void allPath(ArrayList<Edge> graph[], int sr, int dst,String path){

if(sr==dst){
System.out.println(path+dst);
}

for(int i=0;i<graph[sr].size();i++){
   Edge e = graph[sr].get(i);
   allPath(graph, e.dest,dst,path+sr);
}

}

public static void main(String[] args){

int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];
creation(graph);
allPath(graph,1,4,"");
}
}