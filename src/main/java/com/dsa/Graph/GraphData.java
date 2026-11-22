package com.dsa.Graph;

import java.util.*;

/**
 * Clase de datos (Data Object) que encapsula la estructura interna del Grafo.
 * Solo contiene el estado, sin lógica de negocio.
 */
public class GraphData {

    // Mapa que almacena la lista de vecinos para cada vértice (nodo).
    private Map<Integer, List<Integer>> adjList;

    /**
     * Constructor por defecto. Inicializa la estructura interna con un mapa vacío.
     */
    public GraphData() {
        this.adjList = new HashMap<>();
    }

    /**
     * Obtiene el mapa de adyacencia interno.
     * @return El Map<Integer, List<Integer>> que representa el grafo.
     */
    public Map<Integer, List<Integer>> getAdjList() {
        return adjList;
    }

    /**
     * Método auxiliar para verificar si un vértice existe en la estructura de datos.
     * @param vertex El identificador del vértice a verificar.
     * @return true si el vértice está presente, false en caso contrario.
     */
    public boolean containsVertex(int vertex) {
        return adjList.containsKey(vertex);
    }

    /**
     * Añade un vértice (nodo) al mapa de adyacencia. 
     * Este método es una operación de mutación del estado interno.
     * @param vertex El identificador entero del nuevo vértice.
     */
    public void addVertex(int vertex) {
        if (!adjList.containsKey(vertex)) {
            adjList.put(vertex, new LinkedList<>());
        }
    }

    /**
     * Añade una arista dirigida al mapa de adyacencia. 
     * Este método es una operación de mutación del estado interno.
     * @param source El vértice de origen.
     * @param destination El vértice de destino.
     */
    public void addEdge(int source, int destination) {
        // Asegurarse de que ambos vértices existan antes de añadir la arista.
        if (!adjList.containsKey(source)) {
            addVertex(source);
        }
        if (!adjList.containsKey(destination)) {
            addVertex(destination);
        }

        // Añadir la conexión en la lista de adyacencia del origen si no existe ya.
        if (!adjList.get(source).contains(destination)) {
            adjList.get(source).add(destination);
        }
    }
}