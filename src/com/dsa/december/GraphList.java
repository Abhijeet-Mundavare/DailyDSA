package com.dsa.december;

import java.util.ArrayList;
import java.util.Arrays;


public class GraphList {
    int vertices = 5;
    ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

    GraphList(){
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

    public static void main(String[] args) {
        GraphList graphList = new GraphList();
        graphList.addEdge(0, 1);
        graphList.addEdge(0, 2);
        graphList.addEdge(1, 3);
        graphList.addEdge(2, 4);

        graphList.display();
    }
}
