// Problem: Traverse a graph using breadth-first search.

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class graphBFS{
    public static void bfs(int start,List<List<Integer>>graph){
        Boolean []visited=new Boolean[graph.size()];
        Queue<Integer>q=new LinkedList<>();
        visited[start]=true;
        q.offer(start);
        while(q.isEmpty()){
            int cur=q.poll();
            System.out.println(cur+" ");
        
        for(int n:graph.get(cur)){
            if(!visited[n]){
                visited[n]=true;
                q.offer(n);

            }

        }
    }

    }
    public static void main(String args[]){
        int vertice=5;
        List<List<Integer>>graph=new ArrayList<>();
        for(int i=0;i<vertice;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(0).add(3);
        graph.get(0).add(4);
        bfs(0,graph);

    }
}