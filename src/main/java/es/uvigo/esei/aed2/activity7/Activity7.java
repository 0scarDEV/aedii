package es.uvigo.esei.aed2.activity7;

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

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import es.uvigo.esei.aed2.graph.Edge;
import es.uvigo.esei.aed2.graph.Graph;
import es.uvigo.esei.aed2.graph.Vertex;

public class Activity7 {

    //exercise 1
    public static <T, E> Set<Vertex<T>> getPredecessors(Graph<T, E> graph, Vertex<T> vertex) {
        // Implementa la obtención de predecesores de un vértice en el grafo (Resuelto en presentación con adyacentes, esta es otra implementación)
        /*

        Set<Vertex<T>> setOfPred = new HashSet<>();
        for (Vertex<T> w : graph.getVertices()) {
            Set<Vertex<T>> setOfAdy = graph.getAdjacentsVertex(w);
            if (setOfAdy.contains(vertex)) {
                setOfPred.add(w);
            }
        }
        return setOfPred;

        */

        if (graph.isEmpty()) return new HashSet<>();
        if (!graph.containsVertex(vertex)) {
            return new HashSet<>();
        }

        Set<Vertex<T>> predecessorsSet = new HashSet<>();
        for (Edge<T, E> arco : graph.getEdges()) {
            if (arco.getTarget().equals(vertex)) {
                predecessorsSet.add(arco.getSource());
            }
        }

        return predecessorsSet;
    }

    //exercise 2
    public static <T, E> boolean isDrain(Graph<T, E> graph, Vertex<T> vertex) {
        /*int gradoEntrada = getPredecessors(graph, vertex).size();
        return gradoEntrada == graph.numberOfVertices() - 1 && graph.getAdjacentsVertex(vertex).isEmpty();*/

        // Implementa la comprobación de si un vértice es sumidero
        if (graph.isEmpty()) return false;
        if (!graph.containsVertex(vertex)) {
            return false;
        }

        // El grado de entrada es igual al número de vértices menos uno
        int numVertices = graph.numberOfVertices();
        int gradoEntrada = getPredecessors(graph, vertex).size();
        if (gradoEntrada == numVertices - 1) {
            Set<Vertex<T>> adyacentsSet = graph.getAdjacentsVertex(vertex);

            // El grado de salida es 0
            return adyacentsSet.isEmpty();
        }

        return false;
    }

    //exercise 3
    public static <T, E> boolean isRegular(Graph<T, E> graph) {
        /*
        Iterator<Vertex<T>> iterator = graph.getVertices().iterator();
        if (!iterator.hasNext()) return true; // Si no hay, está vacío y por tanto es regular
        Vertex<T> primero = iterator.next();
        int degree = graph.getAdjacentsVertex(primero).size();
        while (iterator.hasNext()) {
            Vertex<T> current = iterator.next();
            if (graph.getAdjacentsVertex(current).size() != degree) return false;
        }
        * */

        // Implementa la comprobación de si el grafo es regular
        if (graph.isEmpty()) return true;

        int numVertices = -1; // -1 como parámetro de control
        for (Vertex<T> vertice : graph.getVertices()) {
            int numVerticesActual = graph.getAdjacentsVertex(vertice).size();

            // Si es la primera iteración, asignamos el valor
            if (numVertices == -1) {
                numVertices = numVerticesActual;
            }

            // Si el número de vertices no es igual al anterior, no es regular
            if (numVertices != numVerticesActual) return false;
        }
        return true;
    }

    //exercise 4
    public static <T, E> boolean isConnectedFromVertex(Graph<T, E> graph, Vertex<T> vertex) {
        // Implementa la comprobación de si el grafo es conexo desde un vértice
        if (graph.isEmpty()) return false;
        // Hago un recorrido en profundidad (DFS) desde el vértice dado y compruebo si se visitan todos los vértices. Si son todos, es conexo desde ese vértice.
        Set<Vertex<T>> visited = new HashSet<>();
        dfs(graph, vertex, visited);
        return visited.size() == graph.getVertices().size();
    }

    // Copiado de los apuntes
    private static <T, E> void dfs(Graph<T, E> graph, Vertex<T> vertex, Set<Vertex<T>> visited) {
        visited.add(vertex);
        for (Vertex<T> adj : graph.getAdjacentsVertex(vertex)) {
            if (!visited.contains(adj))
                dfs(graph, adj, visited);
        }
    }

    //exercise 5
    public static <T, E> boolean thereIsPathBetweenVertices(Graph<T, E> graph, Vertex<T> source, Vertex<T> target) {
        // Implementa la comprobación de si existe un camino entre dos vértices
        for (Edge<T,E> e : graph.getEdges()) {
            if (e.getSource().equals(source) && e.getTarget().equals(target)) return true;
        }
        return false;
    }

    //exercise 6
    public static <T, E> boolean isACycle(Graph<T, E> graph, List<Vertex<T>> path) {
        // Implementa la comprobación de si una lista de vértices forma un ciclo en el grafo


        return false;
    }

    //exercise 7
    public static <T, E> int numberOfConnectedComponents(Graph<T, E> graph) {
        // TODO: Implementa el cálculo del número de componentes conexas en el grafo
        return 0;
    }
}
