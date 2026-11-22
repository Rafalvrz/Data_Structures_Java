package com.dsa.Graph;

import java.util.*;

/**
 * Servicio de utilidad que contiene la lógica algorítmica para operar sobre un Grafo.
 * Este servicio es desacoplado del estado (GraphData), recibiéndolo por inyección de dependencias.
 */
public class ServiceGraph {

    private final GraphData graphData;

    /**
     * Constructor que requiere una instancia de GraphData para poder operar.
     * @param graphData La estructura de datos del grafo sobre la cual se ejecutarán los algoritmos.
     */
    public ServiceGraph(GraphData graphData) {
        this.graphData = graphData;
    }

    /**
     * Realiza un recorrido en amplitud (Breadth-First Search - BFS) del grafo, 
     * comenzando desde el vértice especificado.
     * Este método es fundamental para explorar todos los nodos alcanzables desde un punto inicial.
     * 
     * @param startVertex El vértice desde donde comenzar la búsqueda.
     */
    public void bfs(int startVertex) {
        // Verificar si el vértice de inicio existe en el estado del grafo.
        if (!graphData.containsVertex(startVertex)) {
            System.out.println("\n[ERROR] Vértice de inicio " + startVertex + " no encontrado en el grafo.");
            return;
        }

        System.out.println("\n--- Iniciando BFS desde el vértice " + startVertex + " ---");
        
        // Cola para gestionar los vértices a visitar (FIFO)
        Queue<Integer> queue = new LinkedList<>();
        // Conjunto para rastrear nodos visitados y evitar ciclos infinitos
        Set<Integer> visited = new HashSet<>();

        queue.add(startVertex);
        visited.add(startVertex);

        while (!queue.isEmpty()) {
            int currentVertex = queue.poll();
            System.out.print(currentVertex + " "); // Procesar el nodo actual

            // Obtener los vecinos del vértice actual desde la capa de datos
            List<Integer> neighbors = graphData.getAdjList().getOrDefault(currentVertex, Collections.emptyList());
            
            for (int neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor); // Añadir el vecino a la cola para visitarlo después
                }
            }
        }
        System.out.println("\n--- BFS finalizado ---");
    }

    /**
     * Imprime la representación completa del grafo (Lista de Adyacencia) utilizando los datos internos.
     */
    public void printGraph() {
        System.out.println("\n=========================================");
        System.out.println("Representación Completa del Grafo (Adjacency List):");
        Map<Integer, List<Integer>> adjList = graphData.getAdjList();

        for (Map.Entry<Integer, List<Integer>> entry : adjList.entrySet()) {
            System.out.print("Vértice " + entry.getKey() + " está conectado a: ");
            System.out.println(entry.getValue());
        }
        System.out.println("=========================================");
    }
}