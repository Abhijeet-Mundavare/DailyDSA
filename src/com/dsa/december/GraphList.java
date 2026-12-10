package com.dsa.december;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;


public class GraphList {
    int vertices;
    ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

    GraphList(int vertices){
        this.vertices = vertices;
        for(int i=0; i< vertices; i++){
            graph.add(new ArrayList<>());
        }

    }

    public void addEdge(int source, int destination) {
       graph.get(source).add(destination);
       graph.get(destination).add(source);
    }

    public void display(){
        for(int i=0; i<this.graph.size(); i++){
            System.out.println(graph.get(i));
        }
    }

    public boolean isConnected(int source, int destination) {
        if (graph.get(source).contains(destination))
            return true;

        return false;
    }

    public void bfs(int start) {
        Queue<Integer> q1 = new LinkedList<>();
        boolean[] visited = new boolean[5];

        q1.offer(start);
        visited[start] = true;

        while(!q1.isEmpty()) {
            int current = q1.poll();
            System.out.print(current + " ");

            for(int neighbour : graph.get(current)) {
                if(visited[neighbour] == false) {
                    visited[neighbour] = true;
                    q1.offer(neighbour);
                }
            }
        }
    }

    public static void main(String[] args) {
        GraphList g = new GraphList(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        g.bfs(0);
    }
}
