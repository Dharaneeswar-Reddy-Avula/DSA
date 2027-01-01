import java.util.ArrayList;
import java.util.*;
public class Graphs{

    public static void bfs(int start,ArrayList<ArrayList<Integer>> adj,int V){
        boolean[] visited=new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        visited[start]=true;
        q.add(start);
        while(!q.isEmpty()){
            int node=q.poll();
            System.out.print(node+" ");
            for(int neighbour:adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }

        }
    }
    public static void dfsStack(int start,ArrayList<ArrayList<Integer>> adj,int V){
        boolean[] visited=new boolean[V];
        Stack<Integer> s = new Stack<>();
        visited[start]=true;
        s.push(start);
        while(!s.isEmpty()){
            int node=s.pop();
            System.out.print(node+" ");
            for(int neighbour:adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    s.push(neighbour);
                }
            }
        }
    }

    public static void dfsRecursion(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        visited[node]=true;
        System.out.print(node+" ");
        for(int neighbour:adj.get(node)){
            if(!visited[neighbour]){
                dfsRecursion(neighbour,adj,visited);
            }
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter no of nodes: ");
        int n=sc.nextInt();
        System.out.print("Enter no of Edges: ");
        int m=sc.nextInt();
        int[][] adjm = new int[n][n];
        ArrayList<ArrayList<Integer>> adj =new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }


//for undirected graph
        for(int i=0;i<m;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
            //adj matrix
            adjm[u][v]=1;
            adjm[v][u]=1;
        }

//printing the the adjacency List
        System.out.println("Adjacency List");
        for(int i=0;i<n;i++){
            System.out.println(i+"=>"+adj.get(i));
        }

//Adjacency Matrix
        System.out.println("Adjacency Matrix");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(adjm[i][j]+" ");
            }
            System.out.println();
        }
        System.out.print("BFS Traversal: ");
        bfs(0,adj,n);
        System.out.println();
        System.out.print("DFS Traversal: ");
        dfsStack(0,adj,n);
        System.out.println();
        System.out.print("DFS Traversal (Recursive): ");
        boolean[] visited = new boolean[n];
        dfsRecursion(0,adj,visited);
        System.out.println();
        sc.close();
    }
}