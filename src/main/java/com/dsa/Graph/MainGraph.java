package com.dsa.Graph;

/**
 * Clase principal de demostración para probar la funcionalidad del Grafo.
 * Este componente actúa como el punto de entrada (Client Code) y orquesta 
 * la interacción entre GraphData (estado) y ServiceGraph (lógica).
 */
public class MainGraph {
    public static void main(String[] args) {
        // ==============================================================
        // PASO 1: Inicializar el estado del grafo usando GraphData
        // ==============================================================
        System.out.println("--- [FASE DE INICIALIZACIÓN] ---");
        GraphData graphData = new GraphData();

        // Añadir vértices (Nodos)
        graphData.addVertex(1);
        graphData.addVertex(2);
        graphData.addVertex(3);
        graphData.addVertex(4);
        graphData.addVertex(5);

        // Añadir aristas (Conexiones) - El estado del grafo se modifica aquí.
        // Ejemplo de un grafo simple: 1 -> 2, 1 -> 3; 2 -> 4; 3 -> 5
        System.out.println("\n--- Añadiendo Aristas ---");
        graphData.addEdge(1, 2);
        graphData.addEdge(1, 3);
        graphData.addEdge(2, 4);
        graphData.addEdge(3, 5);
        // Conexión más compleja para probar el recorrido: 4 -> 5
        graphData.addEdge(4, 5);

        // Mostrar la estructura completa del grafo (solo lectura de datos)
        System.out.println("\n=========================================");
        System.out.println("ESTADO DEL GRAFO CARGADO:");
        // Usamos el método de impresión que está en ServiceGraph para mantener la coherencia, 
        // aunque idealmente GraphData podría tener un printGraph(). Lo llamaremos desde aquí por ahora.
        ServiceGraph tempService = new ServiceGraph(graphData);
        tempService.printGraph();
        System.out.println("=========================================");


        // ==============================================================
        // PASO 2: Usar la lógica algorítmica (BFS) a través de ServiceGraph
        // ==============================================================
        System.out.println("\n\n--- [FASE DE EJECUCIÓN ALGORÍTMICA] ---");

        // Creamos el servicio, inyectándole el estado del grafo que acabamos de construir.
        ServiceGraph graphService = new ServiceGraph(graphData);

        // Ejecutar un algoritmo de recorrido (BFS) desde el nodo 1
        int startNode = 1;
        System.out.println("Intentando ejecutar BFS desde el vértice " + startNode + "...");
        graphService.bfs(startNode);

        // Probar con un nodo que no existe para verificar manejo de errores
        int nonExistentNode = 99;
        System.out.println("\n\nIntentando ejecutar BFS desde el vértice inexistente " + nonExistentNode + "...");
        graphService.bfs(nonExistentNode);
    }
}