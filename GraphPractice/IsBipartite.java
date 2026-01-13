import java.util.*;
class IsBipartite{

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

graph[0].add(new Edge(0,1));
graph[1].add(new Edge(1,0));

graph[1].add(new Edge(1,2));
graph[2].add(new Edge(2,1));

graph[1].add(new Edge(1,4));
graph[4].add(new Edge(4,1));

graph[2].add(new Edge(2,3));
graph[3].add(new Edge(3,2));

graph[3].add(new Edge(3,4));
graph[4].add(new Edge(4,3));

//graph[3].add(new Edge(3,1));
//graph[1].add(new Edge(1,3));

//graph[4].add(new Edge(4,2));
//graph[2].add(new Edge(2,4));


}

public static boolean isPartite(ArrayList<Edge> graph[]){

int col[] = new int[graph.length];

for(int i=0;i<col.length;i++){
    col[i]=-1;
}

Queue<Integer> q= new LinkedList<>();

for(int i=0;i<graph.length;i++){
       q.add(i);
       col[0]=1;  // red color-1 and blue color -0

       while(!q.isEmpty()){
          int curr = q.poll();

          for(int j=0;j<graph[curr].size();j++){
               Edge e = graph[curr].get(j);

               if(col[e.dest]==-1){
                  int nxtcol= col[curr]==0?1:0;
                  col[e.dest]=nxtcol;
                  q.add(e.dest);
                }

              else if(col[curr]==col[e.dest]){

                  return false;
                }
           }
       }
}
return true;

}

public static void main(String[] args){

int v=5;
@SuppressWarnings("unchecked")
ArrayList<Edge> graph[]= new ArrayList[v];

creation(graph);
System.out.println(isPartite(graph));
}
}