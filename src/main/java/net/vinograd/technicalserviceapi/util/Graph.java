package net.vinograd.technicalserviceapi.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph<T> {

    private final Map<T, List<T>> map;

    public Graph(Map<T, List<T>> map) {
        this.map = Map.copyOf(map);
    }

    public Graph() {
        this.map = new HashMap<>();
    }

    public void addVertex(T vertex) {
        map.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(T vertex, T neighbor) {
        addVertex(vertex);
        addVertex(neighbor);

        map.get(vertex).add(neighbor);
        map.get(neighbor).add(vertex);
    }

    public List<T> getNeighbors(T vertex) {
        return map.getOrDefault(vertex, new ArrayList<>());
    }

}