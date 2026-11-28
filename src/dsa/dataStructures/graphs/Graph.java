package dsa.dataStructures.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/*
    0 → [1]
    1 → [0, 2, 3]
    2 → [1]
    3 → [1, 4]
    4 → [3]
 */
// Building the adjacency list takes O(V+E) time and O(V+E) space
public class Graph {
    public static void main(String[] args) {
        int n = 5;
        List<List<Integer>>adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(1);
        adj.get(3).add(1);
        adj.get(3).add(4);
        adj.get(4).add(3);

        System.out.println(adj);

    }

    // Time complexity is O(V+E) for entire traversal
    static void dfs(int node, List<List<Integer>>adj, boolean[] vis){
        vis[node] = true;

        for(int i: adj.get(node)){
            if(!vis[i]){
                dfs(i, adj, vis);
            }
        }
    }

    static void bfs(int node, List<List<Integer>>adj, int n){
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(node);
        vis[node]=true;

        while(!q.isEmpty()){
            int front = q.poll();
            for(int i: adj.get(front)){
                if(!vis[i]){
                    vis[i] = true;
                    q.offer(i);
                }
            }
        }
    }

    // In an undirected graph if visited node is not parent its a cycle
    static boolean hasCycle(int node, int parent, List<List<Integer>>adj, boolean[] vis){
        vis[node] = true;
        for(int i: adj.get(node)){
            if(!vis[i]){
                hasCycle(i, node, adj, vis);
            }else if(i != node){
                return true;
            }
        }
        return false;
    }

    // BFS can find the shortest path in an unweighted graph
    // we will store shortest distance to each node in an array, initialized to -1 for unvisited nodes.

}
