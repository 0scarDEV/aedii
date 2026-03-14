package es.uvigo.esei.aed2.activity3.implementation;

import es.uvigo.esei.aed2.tree.binary.BinaryTree;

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

import es.uvigo.esei.aed2.tree.exceptions.EmptyTreeException;

import static java.util.Objects.requireNonNull;

public class LinkedBinaryTree<T> implements BinaryTree<T> {
    private LinkedBinaryTreeNode<T> rootNode;

    public LinkedBinaryTree() {
        this.rootNode = null;
    }

    public LinkedBinaryTree(LinkedBinaryTreeNode<T> node) throws NullPointerException {
        this.rootNode = node;
    }

    public LinkedBinaryTree(T value) throws NullPointerException {
        this(value, new LinkedBinaryTree<>(), new LinkedBinaryTree<>());
    }

    public LinkedBinaryTree(T value, BinaryTree<T> leftChild, BinaryTree<T> rightChild) {
        // Esto es equivalente al metodo requireNonNull();
        /*if (value == null) throw new NullPointerException();
        this.rootNode = new LinkedBinaryTreeNode<>(value);*/

        this.rootNode = new LinkedBinaryTreeNode<>(
            requireNonNull(value, "Null values not allowed"),
            buildLinkedBinaryTreeNode(requireNonNull(leftChild, "Left child must not be null")),
            buildLinkedBinaryTreeNode(requireNonNull(rightChild, "Right child must not be null"))
        );
    }

    private static <T> LinkedBinaryTreeNode<T> buildLinkedBinaryTreeNode(BinaryTree<T> tree) {
        if (tree == null) return null;
        if (tree.isEmpty()) return null;

        return new LinkedBinaryTreeNode<>(
            tree.getRootValue(),
            buildLinkedBinaryTreeNode(tree.getLeftChild()),
            buildLinkedBinaryTreeNode(tree.getRightChild())
        );
    }

    // Métodos lanzan excepción
    @Override
    public T getRootValue() throws EmptyTreeException {
        if (rootNode == null) throw new EmptyTreeException();
        return this.rootNode.getValue();
    }

    @Override
    public void setRootValue(T value) throws EmptyTreeException, NullPointerException {
        if (this.isEmpty()) throw new EmptyTreeException();
        if (value == null) throw new NullPointerException();
        this.rootNode.setValue(value);
    }

    @Override
    public boolean contains(T value) {
        if (value == null) return false;
        if (this.isEmpty()) return false;
        return contains(rootNode, value);
    }

    private boolean contains(LinkedBinaryTreeNode<T> node, T value) {
        if (node == null) return false;
        if (node.getValue().equals(value)) return true;
        return contains(node.getLeftChild(), value) || contains(node.getRightChild(), value);
    }

    @Override
    public boolean hasLeftChild() {
        if (rootNode == null) return false;
        return this.rootNode.hasLeftChild();
    }

    @Override
    public BinaryTree<T> getLeftChild() throws EmptyTreeException {
        if (this.rootNode == null) throw new EmptyTreeException();
        if (this.rootNode.getLeftChild() == null) return new LinkedBinaryTree<>();
        return new LinkedBinaryTree<>(this.rootNode.getLeftChild());
    }

    @Override
    public void setLeftChild(BinaryTree<T> leftChild) throws EmptyTreeException, NullPointerException {
        if (this.isEmpty()) throw new EmptyTreeException();
        requireNonNull(leftChild, "Left child must not be null");
        rootNode.setLeftChild(buildLinkedBinaryTreeNode(leftChild));
    }

    @Override
    public void removeLeftChild() throws EmptyTreeException {
        if (this.isEmpty()) throw new EmptyTreeException();
        this.rootNode.setLeftChild(null);
    }

    @Override
    public void removeRightChild() throws EmptyTreeException {
        if (this.isEmpty()) throw new EmptyTreeException();
        this.rootNode.setRightChild(null);
    }

    @Override
    public boolean hasRightChild() {
        if (rootNode == null) return false;
        return rootNode.hasRightChild();
    }

    @Override
    public BinaryTree<T> getRightChild() throws EmptyTreeException {
        if (this.rootNode == null) throw new EmptyTreeException();
        if (this.rootNode.getRightChild() == null) return new LinkedBinaryTree<>();
        return new LinkedBinaryTree<>(this.rootNode.getRightChild());
    }

    @Override
    public void setRightChild(BinaryTree<T> rightChild) throws EmptyTreeException, NullPointerException {
        if (this.isEmpty()) throw new EmptyTreeException();
        requireNonNull(rightChild, "Right child must not be null");
        rootNode.setRightChild(buildLinkedBinaryTreeNode(rightChild));
    }


    @Override
    public void clear() {
        this.rootNode = null;
    }

    @Override
    public boolean isEmpty() {
        return this.rootNode == null;
    }
}
