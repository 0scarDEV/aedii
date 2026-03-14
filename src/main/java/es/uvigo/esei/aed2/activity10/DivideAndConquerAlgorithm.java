package es.uvigo.esei.aed2.activity10;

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

public class DivideAndConquerAlgorithm {
    // Exercise 1
    public static int quickSelection(int[] array, int k_minor, int i, int j) {
        // Caso base
        if (i >= j) return array[i];

        // Buscar la posición del pivote
        int pivotPos = searchPivotPosition(i, j, array);
        // Si no se encuentra un pivote (todos los elementos son iguales)
        if (pivotPos == -1) return array[i];

        // Si se encuentra, particionar
        int pivotValue = array[pivotPos];
        int indexPivote = partition(i, j + 1, pivotValue, array);     // índice donde comienzan >= al pivote

        // Calculamos cuántos elementos hay en la parte izquierda (menores al pivote)
        int numElementosIzq = indexPivote - i;
        if (k_minor <= numElementosIzq) { // El elemento está en la partición izquierda
            return quickSelection(array, k_minor, i, indexPivote - 1);
        } else { // El elemento está en la partición derecha (o es el pivote)
            // Restamos los elementos de la izquierda al k buscado
            return quickSelection(array, k_minor - numElementosIzq, indexPivote, j);
        }
    }

    /*
     * Entre dos elementos diferentes el pivote será el mayor. Devuelve la posición del elemento pivote.
     */
    private static int searchPivotPosition(int i, int j, int[] array) {
        int first = array[i];
        int k = i + 1;

        while (k <= j) {
            if (array[k] > first) {
                return k;
            } else if (array[k] < first) {
                return i;
            } else {
                k++;
            }
        }
        // Si llega al endal del array y todos los elementos son iguales
        return -1;
    }

    /*
     * Distribuye el array en menores que pivote, y mayores e igual a pivote.
     * Devuelve la posición del primer elemento de los mayores.
     */
    private static int partition(int i, int j, int pivot, int[] array) {
        int right = i;
        int left = j - 1; // privote está en la última posición
        do {

            while (array[right] < pivot) {
                right++;
            }

            while (array[left] >= pivot) {
                left--;
            }

            if (right < left) {
                exchange(right, left, array);
            }
        } while (right <= left);

        return right;
    }

    // Intercambia dos elementos en el array
    private static void exchange(int i, int j, int[] array) {
        int aux = array[i];
        array[i] = array[j];
        array[j] = aux;
    }

    // Exercise 2 TODO
    public static String moveHanoiDiscs(int numDiscs, String startPost, String auxiliaryPost, String endPost) {
        StringBuilder movements = new StringBuilder();
        moveHanoiDiscsRecursive(numDiscs, startPost, auxiliaryPost, endPost, movements);
        return movements.toString();
    }

    private static void moveHanoiDiscsRecursive(
        int numDiscs, String startPost, String auxiliaryPost, String endPost, StringBuilder movements
    ) {

    }

    private static void keepMoving(int n, String postI, String postF, StringBuilder movements) {
        movements.append("Disc ").append(n).append(" from ").append(postI).append(" to ").append(postF).append("\n");
    }

    // Exercise 3
    public static int numberExists(int[] array, int start, int end) {
        // Caso base, no tengo que continuar buscando
        if (start > end) return -1;

        int puntoMedio = (start + end) / 2; // Búsqueda binaria, me posiciono en el index de la mitad.
        // Si el index coincide con el valor, lo he encontrado
        if (puntoMedio == array[puntoMedio]) {
            return puntoMedio;
        } else {
            // Si no coincide, sigo buscando en la mitad que corresponde
            if (puntoMedio < array[puntoMedio]) {
                return numberExists(array, start, puntoMedio - 1);
            } else {
                return numberExists(array, puntoMedio + 1, end);
            }
        }
    }

    // Exercise 4
    public static int searchPositionK(int[] v, int start, int end) {
        int puntoMedio = (start + end) / 2;
        // Caso base, llegué a un extremo sin encontrarlo
        if (puntoMedio == 0 || puntoMedio == v.length - 1) return -1;

        int vAnterior = v[puntoMedio - 1];
        int vActual = v[puntoMedio];
        int vPosterior = v[puntoMedio + 1];

        // Lo encontré
        if (vAnterior > vActual && vActual < vPosterior) {
            return puntoMedio;
        } else {    // No lo encontré
            if (vActual > vPosterior) { // Buscar en el intervalo de la derecha
                return searchPositionK(v, puntoMedio + 1, end);
            } else { // Buscar en el intervalo de la izquierda
                return searchPositionK(v, start, puntoMedio - 1);
            }
        }
    }

    // Exercise 5 TODO
    public static int inversions(int[] array, int start, int end) {
        return 0;
    }

    // Mezcla ordenanado los elmentos de las dos mitades y devuelve el número de inversiones entre ellas
    private static int mergeCount(int[] aux, int start1, int end1, int start2, int end2) {
        int i = start1;
        int j = start2;
        int cont = 0;
        int pos = start2 - start1; // número máximo de diferencias
        ArrayList<Integer> temp = new ArrayList<>();
        while (i <= end1 && j <= end2) {
            if (aux[i] <= aux[j]) {
                temp.add(aux[i++]);
                pos--;
            } else {
                temp.add(aux[j++]);
                cont += pos;
            }
        }
        while (i <= end1) {
            temp.add(aux[i++]);
        }
        while (j <= end2) {
            temp.add(aux[j++]);
        }
        for (i = start1; i <= end2; i++) { // Paso todos los elementos del Temporal al array
            aux[i] = temp.remove(0);
        }
        return cont;
    }
}
