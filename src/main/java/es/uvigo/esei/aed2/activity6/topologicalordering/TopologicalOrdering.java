package es.uvigo.esei.aed2.activity6.topologicalordering;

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

import es.uvigo.esei.aed2.graph.Graph;
import es.uvigo.esei.aed2.graph.Vertex;

import java.util.*;

public class TopologicalOrdering {
    /**
     * Calcula el orden topológico de un grafo dirigido acíclico (DAG).
     *
     * @param graph grafo dirigido acíclico.
     * @return lista de vértices en orden topológico.
     */
    public static <T, E> List<Vertex<T>> getTopologicalOrder(Graph<T, E> graph) {
        // Implementa el cálculo del orden topológico de un grafo
        Map<Vertex<T>, Integer> mapa = new HashMap<>();
        Queue<Vertex<T>> queue = new LinkedList<>();
        List<Vertex<T>> vertices = new ArrayList<>();

        // Se calcula el grado de entrada de cada vértice y se guarda dicha información en un Map<Vertice<E>, Integer>.
        for (Vertex<T> v : graph.getVertices()) {
            int grade = getPredecessors(graph, v).size();
            // Se crea una cola a la que se añaden los vértices con grado 0 y se eliminan del mapa.
            if (grade == 0) {
                queue.add(v);
            } else {
                mapa.put(v, grade);
            }
        }

        // Se sacan vértices de la cola hasta que queda vacía.
        while (!queue.isEmpty()) {
            Vertex<T> v = queue.poll();
            Set<Vertex<T>> adyacentes = graph.getAdjacentsVertex(v);
            // Para cada vértice que se saca, se añade a la salida
            vertices.add(v);
            // y se resta 1 al grado de los vértices adyacentes.
            for (Vertex<T> ady : adyacentes) {
                mapa.put(ady, mapa.get(ady) - 1);
                // Si el grado de alguno de estos vértices adyacentes pasa a ser 0
                if (mapa.get(ady) == 0) {
                    queue.add(ady); // se añade a la cola
                    mapa.remove(ady); // se elimina del mapa
                }
            }
        }

        return vertices;
    }

    private static <T, E> Set<Vertex<T>> getPredecessors(Graph<T, E> graph, Vertex<T> vertex) {
        Set<Vertex<T>> setOfPred = new HashSet<>();
        for (Vertex<T> w : graph.getVertices()) {
            Set<Vertex<T>> setOfAdy = graph.getAdjacentsVertex(w);
            if (setOfAdy.contains(vertex)) {
                setOfPred.add(w);
            }
        }
        return setOfPred;
    }
}
