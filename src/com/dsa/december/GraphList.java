package com.dsa.december;

import java.util.ArrayList;


public class GraphList {
    int vertices = 5;
    ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

    GraphList(){
        for(int i=0; i< vertices; i++){
            graph.add(new ArrayList<>());
        }

    }

    public static void main(String[] args) {

    }
}
