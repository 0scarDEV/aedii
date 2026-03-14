package es.uvigo.esei.aed2.activity2;

/*-
 * #%L
 * AEDII - Activities
 * %%
 * Copyright (C) 2025 Rosalía Laza Fidalgo, María Reyes Pavón Rial,
 * Florentino Fernández Riverola, María Novo Lourés, and Miguel Reboiro Jato
 * %%
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 * #L%
 */

import es.uvigo.esei.aed2.tree.binary.BinaryTree;
import es.uvigo.esei.aed2.tree.binary.LinkedBinaryTree;

public class Activity2 {

    //exercise 1
    public static <T> boolean isComplete(BinaryTree<T> tree) {
        // Implementa la comprobación recursiva de si el árbol es completo.
        // Un árbol es completo si los nodos tienen a dos descendientes o ninguno
        if (tree.isEmpty()) return true;
        if (!tree.hasLeftChild() && !tree.hasRightChild()) return true;
        if (!tree.hasLeftChild() || !tree.hasRightChild()) return false;
        return isComplete(tree.getLeftChild()) && isComplete(tree.getRightChild());
    }

    //exercise 2
    // Implementa la comprobación recursiva de si dos árboles son idénticos
    public static <T> boolean areIdentical(BinaryTree<T> treeA, BinaryTree<T> treeB) {
        if (treeA.isEmpty() && treeB.isEmpty()) return true;
        if (treeA.isEmpty() || treeB.isEmpty()) return false;
        return treeA.getRootValue().equals(treeB.getRootValue()) &&
            areIdentical(treeA.getLeftChild(), treeB.getLeftChild()) &&
            areIdentical(treeA.getRightChild(), treeB.getRightChild());
    }

    //exercise 3
    public static <T> int countNodesInLevel(BinaryTree<T> tree, int level) {
        if (tree.isEmpty()) return 0;
        if (level == 0) return 1;

        int nodosEnNivel = 0;
        if (tree.hasLeftChild()) nodosEnNivel += countNodesInLevel(tree.getLeftChild(), level - 1);
        if (tree.hasRightChild()) nodosEnNivel += countNodesInLevel(tree.getRightChild(), level - 1);
        return nodosEnNivel;
    }

    //exercise 4. Implementa la eliminación recursiva de las hojas de un árbol
    public static <T> BinaryTree<T> removeLeaves(BinaryTree<T> tree) {
        if (tree.isEmpty()) return new LinkedBinaryTree<>();

        if (!tree.hasLeftChild() && !tree.hasRightChild()) {
            return new LinkedBinaryTree<>();
        }

        return new LinkedBinaryTree<>(tree.getRootValue(), removeLeaves(tree.getLeftChild()), removeLeaves(tree.getRightChild()));
    }

    public static <T> BinaryTree<T> copy(BinaryTree<T> tree) {
        if (tree.isEmpty())
            return new LinkedBinaryTree<>();
        else
            return new LinkedBinaryTree<>(tree.getRootValue(),
                copy(tree.getLeftChild()),
                copy(tree.getRightChild()));
    }

    //exercise 5
    public static <T> int calculateHeight(BinaryTree<T> tree) {
        // Implementa el cálculo recursivo de la altura de un árbol
        if (tree.isEmpty()) return -1; // caso base
        if (!tree.hasLeftChild() && !tree.hasRightChild()) return 0; // caso base
        // Me quedo con el máximo de la altura entre sus hijos
        return 1 + Math.max(calculateHeight(tree.getLeftChild()), calculateHeight(tree.getRightChild()));
    }

    //exercise 6
    public static BinaryTree<String> rebuild(String preorder, String inorder) {
        // Implementa la reconstrucción recursiva de un árbol binario a partir de los recorridos preorder e inorder
        if (preorder .isEmpty() || inorder.isEmpty()) return new LinkedBinaryTree<>();

        // Ubicamos la raíz del arbol
        String rootValue = String.valueOf(preorder.charAt(0));
        int rootIndexInInorder = inorder.indexOf(rootValue);

        // Obtengo la cadena de los nodos del subárbol izquierdo y derecho
        // Árbol izquierdo
        String leftInorder = inorder.substring(0, rootIndexInInorder);  // Hasta el root
        String leftPreorder = preorder.substring(1, 1 + leftInorder.length()); // Desde el siguiente de root con longitud de leftInorder
        BinaryTree<String> leftSubtree = rebuild(leftPreorder, leftInorder);

        // Árbol derecho
        String rightInorder = inorder.substring(rootIndexInInorder + 1); // Desde el siguiente de root
        String rightPreorder = preorder.substring(1 + leftInorder.length()); // Desde el siguiente de root
        BinaryTree<String> rightSubtree = rebuild(rightPreorder, rightInorder);

        return new LinkedBinaryTree<>(rootValue, leftSubtree, rightSubtree);
    }

    //exercise 7
    public static <T extends Comparable<T>> boolean isSelectionTree(BinaryTree<T> tree) {
        // FOTO MÓVIL
        return false;
    }

    //exercise 8
    public static <T> boolean isPath(BinaryTree<T> tree, String path) {
        // Implementa la comprobación recursiva de si existe un camino en el árbol que siga la secuencia dada
        if (tree.isEmpty()) return path.isEmpty(); // Si el árbol está vacío, el camino debe estar vacío
        if (path.isEmpty()) return false; // Si el camino está vacío pero el arbol no, el camino no sigue el arbol

        // Si el valor del nodo actual coincide con el primer carácter del camino,
        if (tree.getRootValue().toString().charAt(0) == path.charAt(0)) {
            // continuamos buscando en los hijos con el resto del camino
            String subPath = path.substring(1);
            // Si aún hay camino que recorrer
            if (!subPath.isEmpty())
                return isPath(tree.getLeftChild(), subPath) || isPath(tree.getRightChild(), subPath);

            return true;
        }

        // Si no coincide el valor del nodo con el primer carácter del camino, no hay coincidencia
        return false;
    }

    //exercise 9
    public static <T> BinaryTree<T> copyingToLevel(BinaryTree<T> tree, int level) {
        // TODO: Implementa la copia recursiva del árbol hasta un nivel dado
        return new LinkedBinaryTree<>();
    }

    //exercise 10
    public static <T> boolean isLevelK(BinaryTree<T> tree, T elem, int k) {
        // TODO: Implementa la comprobación recursiva de si un elemento está en el nivel k del árbol
        return false;
    }
}
