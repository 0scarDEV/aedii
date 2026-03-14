package es.uvigo.esei.aed2.activity6.mapofmap;

import es.uvigo.esei.aed2.activity6.HashMap.HashMap;
import es.uvigo.esei.aed2.graph.Edge;
import es.uvigo.esei.aed2.graph.Graph;
import es.uvigo.esei.aed2.graph.Vertex;
import es.uvigo.esei.aed2.map.Map;

import java.util.HashSet;
import java.util.Set;

public class MapOfMap<T, E> implements Graph<T, E> {

    private final Map<Vertex<T>, Map<Vertex<T>, E>> mapOfVertices;

    public MapOfMap() {
        this.mapOfVertices = new HashMap<>();
    }

    public MapOfMap(Set<Vertex<T>> vertices, Set<Edge<T, E>> edges) {
        this.mapOfVertices = new HashMap<>();
        //añadir todos los vertices al mapa principal
        for (Vertex<T> vertex : vertices) {
            this.addVertex(vertex);
        }

        //añadir todas las aristas a los mapas secundarios
        for (Edge<T, E> edge : edges) {
            this.addEdge(edge.getSource(), edge.getTarget(), edge.getLabel());
        }
    }

    @Override
    public boolean isEmpty() {
        return mapOfVertices.size() == 0;
    }

    @Override
    public int numberOfVertices() {
        return mapOfVertices.size();
    }

    @Override
    public boolean containsVertex(Vertex<T> vertex) {
        return mapOfVertices.getKeys().contains(vertex);
    }

    @Override
    public boolean containsEdge(Vertex<T> source, Vertex<T> target, E label) {
        if (!mapOfVertices.getKeys().contains(source)) {
            return false;
        }
        Map<Vertex<T>, E> edgeMap = mapOfVertices.get(source);
        if (!edgeMap.getKeys().contains(target)) {
            return false;
        }
        E edgeLabel = edgeMap.get(target);
        return edgeLabel.equals(label);
    }

    @Override
    public Set<Vertex<T>> getVertices() {
        return mapOfVertices.getKeys();
    }

    @Override
    public Set<Edge<T, E>> getEdges() {
        Set<Edge<T, E>> edges = new HashSet<>();
        for (Vertex<T> source : mapOfVertices.getKeys()) {
            Map<Vertex<T>, E> edgeMap = mapOfVertices.get(source);
            for (Vertex<T> target : edgeMap.getKeys()) {
                E label = edgeMap.get(target);
                edges.add(new Edge<>(source, target, label));
            }
        }
        return edges;
    }

    @Override
    public Set<Vertex<T>> getAdjacentsVertex(Vertex<T> vertex) throws NullPointerException {
        if (vertex == null) {
            throw new NullPointerException("Vertex cannot be null.");
        }
        if (!mapOfVertices.getKeys().contains(vertex)) {
            return new HashSet<>();
        }
        Map<Vertex<T>, E> adjacentMap = mapOfVertices.get(vertex);
        return adjacentMap.getKeys();
    }

    @Override
    public boolean addVertex(Vertex<T> vertex) throws NullPointerException {
        if (vertex == null) {
            throw new NullPointerException("Vertex cannot be null.");
        }
        if (mapOfVertices.getKeys().contains(vertex)) {
            return false;
        }
        mapOfVertices.add(vertex, new HashMap<>());
        return true;
    }

    @Override
    public boolean addEdge(Vertex<T> source, Vertex<T> target, E label) throws NullPointerException, IllegalArgumentException {
        if (source == null || target == null) {
            throw new NullPointerException("Source or target vertex cannot be null.");
        }
        if (!mapOfVertices.getKeys().contains(source) || !mapOfVertices.getKeys().contains(target)) {
            throw new IllegalArgumentException("Source or target vertex does not exist in the graph.");
        }
        Map<Vertex<T>, E> adjacentMap = mapOfVertices.get(source);
        if (adjacentMap.getKeys().contains(target)) {
            return false;
        }
        adjacentMap.add(target, label);
        return true;
    }

    @Override
    public boolean removeVertex(Vertex<T> vertex) throws NullPointerException {
        if (vertex == null) {
            throw new NullPointerException("Vertex cannot be null.");
        }
        if (!mapOfVertices.getKeys().contains(vertex)) {
            return false;
        }

        mapOfVertices.remove(vertex);
        for (Vertex<T> source : mapOfVertices.getKeys()) {
            Map<Vertex<T>, E> adjacentMap = mapOfVertices.get(source);
            if (adjacentMap.getKeys().contains(vertex)) {
                adjacentMap.remove(vertex);
            }
        }
        return true;
    }

    @Override
    public boolean removeEdge(Vertex<T> source, Vertex<T> target, E label) throws NullPointerException {
        if (source == null || target == null) {
            throw new NullPointerException("Source or target vertex cannot be null.");
        }
        if (!mapOfVertices.getKeys().contains(source)) {
            return false;
        }
        Map<Vertex<T>, E> adjacentMap = mapOfVertices.get(source);
        if (!adjacentMap.getKeys().contains(target)) {
            return false;
        }
        E edgeLabel = adjacentMap.get(target);
        if (!edgeLabel.equals(label)) {
            return false;
        }
        adjacentMap.remove(target);
        return true;
    }

    @Override
    public void clear() {
        mapOfVertices.clear();
    }

    public MapOfMap<T,E> reverse() {
        MapOfMap<T, E> mapaReversed = new MapOfMap<>();
        Set<Vertex<T>> verticesOrigen = this.mapOfVertices.getKeys();
        for (Vertex<T> vOrigen : verticesOrigen) {
            Map<Vertex<T>, E> aristas = mapaReversed.mapOfVertices.get(vOrigen);
            Set<Vertex<T>> verticesDestino = aristas.getKeys();
            for (Vertex<T> vDestino : verticesDestino) {
                E etiqueta = aristas.get(vDestino);
                Map<Vertex<T>, E> mapDestino = mapaReversed.mapOfVertices.get(vDestino);
                mapDestino.add(vOrigen, etiqueta);
                mapaReversed.mapOfVertices.add(vDestino, mapDestino);
            }
        }
        return mapaReversed;
    }
}
