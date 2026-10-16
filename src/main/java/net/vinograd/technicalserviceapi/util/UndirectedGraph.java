package net.vinograd.technicalserviceapi.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UndirectedGraph<T> {

    private final Map<T, List<T>> map;

    public UndirectedGraph(Map<T, List<T>> map) {
        this.map = Map.copyOf(map);
    }

    public UndirectedGraph() {
        this.map = new HashMap<>();
    }

    private void addVertex(T vertex) {
        map.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(T vertex, T neighbor) {
        addVertex(vertex);
        addVertex(neighbor);

        map.get(vertex).add(neighbor);
    }

    public List<T> getNeighbors(T vertex) {
        return map.getOrDefault(vertex, new ArrayList<>());
    }

}