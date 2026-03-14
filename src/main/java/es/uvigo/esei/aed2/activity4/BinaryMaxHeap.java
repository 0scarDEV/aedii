package es.uvigo.esei.aed2.activity4;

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

import java.util.ArrayList;

public class BinaryMaxHeap<T extends Comparable<T>> implements MaxHeap<T> {

    // Exercise 1
    private final ArrayList<T> heap;

    public BinaryMaxHeap() {
        this.heap = new ArrayList<>();
        this.heap.addFirst(null);
    }

    /**
     * Comprueba si el heap está vacío.
     *
     * @return true cuando el heap está vacío y false en
     * caso contrario.
     */
    @Override
    public boolean isEmpty() {
        return heap.size() <= 1;
    }

    /**
     * Recupera el mayor elemento del heap.
     *
     * @return el elemento mayor del heap.
     * @throws HeapEmptyException cuando el heap está vacío.
     *                            la raíz es siempre el valor mayor
     */
    @Override
    public T getMaxValue() throws HeapEmptyException {
        if (this.isEmpty())
            throw new HeapEmptyException();
        return heap.get(1);
    }

    /**
     * Elimina y devuelve el elemento mayor del heap.
     *
     * @return el elemento mayor del heap.
     * @throws HeapEmptyException cuando el heap está vacío.
     */
    @Override
    public T removeMaxValue() throws HeapEmptyException {
        if (this.isEmpty())
            throw new HeapEmptyException();
        T maxValue = getMaxValue();
        T lastElement = heap.removeLast();

        if (this.heap.size() > 1) {  // El cero vacío y la raíz (pos1)
            heap.set(1, lastElement);
            sink(1);
        }
        return maxValue;
    }

    /**
     * Mueve el elemento en la posición {@code hollow} hacia arriba en el heap
     * hasta que se cumpla la propiedad de ordenación.
     *
     * @param hollow la posición del elemento a mover.
     */
    private void sink(int hollow) {
        T elem = heap.get(hollow);
        boolean found = false;
        int child = hollow * 2;

        // Mientras no hayamos encontrado el elemento y el hijo esté dentro del rango
        while (!found && child < heap.size()) {
            // Aquí se comprueba el hijo derecho
            if (child + 1 < heap.size()) { // Si está en rango
                if (heap.get(child).compareTo(heap.get(child + 1)) < 0) {
                    child = child + 1;
                }
            }

            if (heap.get(child).compareTo(elem) > 0) {
                heap.set(hollow, heap.get(child));
                hollow = child;
                child = child * 2;  // Aquí siempre será el hijo izquierdo
            } else {
                // Posición correcta
                found = true;
            }
        }

        heap.set(hollow, elem);
    }

    /**
     * Añade un valor al heap.
     *
     * @param value el elemento a añadir.
     * @throws NullPointerException si el valor es null.
     */
    @Override
    public void add(T value) throws NullPointerException {
        if (value == null)
            throw new NullPointerException();
        heap.add(value);
        int child = heap.size() - 1;
        while (child > 1 && value.compareTo(heap.get(child / 2)) > 0) {
            T padre = heap.get(child / 2);
            heap.set(child / 2, value);
            heap.set(child, padre);
            child = child / 2;
        }
    }

    /**
     * Elimina los valores del heap, convirtiéndolo en un heap vacío.
     */
    @Override
    public void clear() {
        heap.clear();
        heap.add(null);
    }

    /**
     * Añade un valor al heap sin mantener la propiedad de ordenacion
     *
     * @param value el elemento a añadir
     * @throws NullPointerException si el valor es null
     */
    @Override
    public void insert(T value) throws NullPointerException {
        if (value == null) throw new NullPointerException("Null values are not allowed");
        heap.add(value);
    }

    /**
     * Restablece el orden en el montículo binario
     */
    @Override
    public void orderHeap() {
        int ultNodoQueNoEsHoja = (heap.size() - 1) / 2;
        for (int i = ultNodoQueNoEsHoja; i > 0; i--) {
            sink(i);
        }
    }
}
