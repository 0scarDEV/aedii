package es.uvigo.esei.aed2.activity3.functional;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import es.uvigo.esei.aed2.activity3.implementation.LinkedBinaryTree;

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

import es.uvigo.esei.aed2.activity3.implementation.LinkedBinaryTreeNode;
import es.uvigo.esei.aed2.tree.binary.BinaryTree;

public class LinkedBinaryTreeWithFunctional<T> extends LinkedBinaryTree<T> implements BinaryTreeWithFunctional<T> {

    public LinkedBinaryTreeWithFunctional() {
        super();
    }

    public LinkedBinaryTreeWithFunctional(T value) {
        super(value);
    }

    public LinkedBinaryTreeWithFunctional(
        T value,
        BinaryTree<T> left,
        BinaryTree<T> right
    ) {
        super(value, left, right);
    }

    @Override
    public void forEach(Consumer<T> action, Predicate<T> filter) {
        forEachPreorder(this, action, filter);
    }

    private void forEachPreorder(LinkedBinaryTree<T> tree, Consumer<T> action, Predicate<T> filter) {
        if (tree.isEmpty()) return;

        T rootValue = tree.getRootValue();
        if (filter.test(rootValue)) {action.accept(rootValue);}

        forEachPreorder((LinkedBinaryTree<T>) tree.getLeftChild(), action, filter);
        forEachPreorder((LinkedBinaryTree<T>) tree.getRightChild(), action, filter);
    }

    @Override
    public <E> BinaryTree<E> map(Function<T, E> mapper) {
        return mapPreorder(this, mapper);
    }

    private <E> BinaryTree<E> mapPreorder(BinaryTree<T> tree, Function<T,E> mapper) {
        if (tree.isEmpty()) return new LinkedBinaryTree<>();

        // Raiz
        E root = (mapper.apply(tree.getRootValue()));
        // Hijo izq
        BinaryTree<E> izq = (mapPreorder(tree.getLeftChild(), mapper));
        // Hijo der
        BinaryTree<E> der = (mapPreorder(tree.getRightChild(), mapper));

        return new LinkedBinaryTree<>(root, izq, der);
    }

}
