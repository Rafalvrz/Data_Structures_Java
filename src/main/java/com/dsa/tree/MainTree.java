package com.dsa.tree;

/**
 * Clase principal de demostración para probar las funcionalidades del Árbol Binario de Búsqueda (BST).
 * Este método demuestra la inserción recursiva y el recorrido Inorder.
 */
public class MainTree {
    public static void main(String[] args) {
        // 1. Inicializar el árbol con un nodo raíz inicial (ejemplo: 50)
        Node root = new Node(50);
        TreeService treeService = new TreeService(root);

        System.out.println("--- Demostración de Árbol Binario de Búsqueda (BST) ---");
        System.out.println("Nodo Raíz inicial: " + root.value);

        // 2. Valores a insertar en orden aleatorio para probar la recursividad y el BST
        int[] valuesToInsert = {30, 70, 20, 40, 60, 80, 10};

        System.out.println("\n[PASO 1] Insertando valores: " + java.util.Arrays.toString(valuesToInsert));
        // 3. Realizar la inserción de todos los valores
        for (int value : valuesToInsert) {
            treeService.insert(value);
        }
        System.out.println("\n[PASO 2] Inserción completada.");

        // 4. Mostrar el árbol usando el recorrido Inorder
        treeService.inOrderTraversal();
    }
}