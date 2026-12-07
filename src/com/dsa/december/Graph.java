package com.dsa.december;

public class Graph {

    int vertices = 5;
    int[][] graph = new int[vertices][vertices];


    public void addEdge(int source, int destination){
        graph[source][destination] = 1;
        graph[destination][source] = 1;
    }

    public void displayGraph(){
        for(int i=0; i< graph.length; i++){
            for (int j=0; j< graph.length; j++){
                System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }
    }

    public boolean isConnected(int source, int destination) {
        if(graph[source][destination] == 1 && graph[destination][source] == 1)
            return true;

        return false;
    }




 //         0   1   2   3   4
 //   0     0   1   1   0   0
//    1     1   0   0   1   0
//    2     1   0   0   0   1
//    3     0   1   0   0   0
//    4     0   0   1   0   0
//
//


    public static void main(String[] args) {
        Graph g = new Graph();
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.displayGraph();
    }
}
