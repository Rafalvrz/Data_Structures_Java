package com.dsa.tree;

/**
 * Servicio de utilidad para manejar operaciones en estructuras de Árbol Binario de Búsqueda (BST).
 * Proporciona métodos estáticos para la inserción recursiva y el recorrido Inorder.
 */
public class TreeService {

    private Node root;

    /**
     * Constructor privado o con un método inicializador que establece el nodo raíz del árbol.
     * @param root El nodo raíz inicial del BST.
     */
    public TreeService(Node root) {
        this.root = root;
    }

    /**
     * Inserta un nuevo valor en el Árbol Binario de Búsqueda (BST).
     * Utiliza recursividad para mantener la propiedad del BST: 
     * los valores menores van a la izquierda, y los mayores van a la derecha.
     * 
     * @param value El valor entero a insertar.
     * @return El nodo raíz actualizado después de la inserción (puede ser el mismo).
     */
    public Node insert(int value) {
        // Llama al método recursivo para manejar la lógica de inserción
        this.root = recursiveInsert(this.root, value);
        return this.root;
    }

    /**
     * Método recursivo auxiliar para realizar la inserción en el BST.
     * 
     * @param currentRoot El nodo actual en la recursión.
     * @param value El valor a insertar.
     * @return El nodo raíz de la sub-rama después de la posible inserción.
     */
    private Node recursiveInsert(Node currentRoot, int value) {
        // Caso base: Si el árbol está vacío en este punto, creamos un nuevo nodo y lo devolvemos.
        if (currentRoot == null) {
            return new Node(value);
        }

        // Lógica de BST: Comparar con el valor actual del nodo
        if (value < currentRoot.value) {
            // Ir a la izquierda
            currentRoot.left = recursiveInsert(currentRoot.left, value);
        } else if (value > currentRoot.value) {
            // Ir a la derecha
            currentRoot.right = recursiveInsert(currentRoot.right, value);
        } 
        // Si el valor es igual, simplemente ignoramos la inserción para evitar duplicados.
        return currentRoot;
    }

    /**
     * Realiza un recorrido Inorder (Izquierda -> Raíz -> Derecha) del árbol y muestra los valores en consola.
     * El recorrido Inorder de un BST siempre imprime los elementos en orden ascendente.
     */
    public void inOrderTraversal() {
        System.out.print("Inorder Traversal (Orden Ascendente): ");
        inOrderRecursive(this.root);
        System.out.println();
    }

    /**
     * Método recursivo auxiliar para el recorrido Inorder.
     * 
     * @param node El nodo actual a procesar.
     */
    private void inOrderRecursive(Node node) {
        if (node != null) {
            // 1. Recorrer la sub-rama izquierda
            inOrderRecursive(node.left);

            // 2. Procesar el nodo actual (imprimir valor)
            System.out.print(node.value + " ");

            // 3. Recorrer la sub-rama derecha
            inOrderRecursive(node.right);
        }
    }
}