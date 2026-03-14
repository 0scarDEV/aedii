package es.uvigo.esei.aed2.activity6.relatedwords;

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
import java.util.List;

import es.uvigo.esei.aed2.activity6.mapofmap.MapOfMap;
import es.uvigo.esei.aed2.graph.Graph;
import es.uvigo.esei.aed2.graph.Vertex;
import es.uvigo.esei.aed2.map.HashMap;
import es.uvigo.esei.aed2.map.Map;

public class RelatedWords {
    /**
     * Construye un grafo que representa las relaciones entre las palabras.
     *
     * @param words palabras a relacionar.
     * @return grafo de palabras relacionadas.
     */
    public static Graph<String, Integer> buildGraph(List<String> words) {
        // Implementa la construcción del grafo de palabras relacionadas
        MapOfMap<String, Integer> graph = new MapOfMap<>();

        // Generamos el diccionario
        Map<String, ArrayList<String>> diccionario = new HashMap<>();
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                String key = word.substring(0, i) + '_' + word.substring(i + 1);
                if (!diccionario.getKeys().contains(key)) {
                    diccionario.add(key, new ArrayList<>());
                }
                diccionario.get(key).add(word);
            }
            graph.addVertex(new Vertex<>(word));
            /*for (String key : diccionario.getKeys()) {
                if (diccionario.get(key).contains(word)) continue; // Ya está añadida

                // Comprobamos char a char si son iguales (la clave "_ool" con "pool")
                int underScorePos = key.indexOf('_');
                boolean areEqualWords = true;
                for (int i = 0; i < key.length(); i++) {
                    if (i == underScorePos) continue; // Si estamos en la barrabaja, no comprobamos si los caracteres son iguales
                    // Si ambos caracteres no coinciden, seteamos la flag a false y terminamos bucle.
                    if (word.charAt(i) != key.charAt(i)) {
                        areEqualWords = false;
                        break;
                    }
                }

                // Si son la misma palabra (teniendo en cuenta el comodin), lo añadimos
                if (areEqualWords) diccionario.get(key).add(word);
            }*/
        }

        // Recorremos el diccionario
        for (String key : diccionario.getKeys()) {
            ArrayList<String> relatedWords = diccionario.get(key);
            for (String origen : relatedWords) {
                for (String destino : relatedWords) {
                    if (destino.equals(origen)) continue; // No nos añadimos a nosotros mismos
                    graph.addEdge(new Vertex<>(origen), new Vertex<>(destino), 0);
                }
            }
        }

        return graph;
    }

    /*

        // Sacamos las palabras clave.
        AdjacencyList<String, Integer> graph = new AdjacencyList<>();
        for (String word : words) {
            String wordAux;
            for (int i = 0; i < word.length(); i++) {
                wordAux = word.substring(0, i) + '_' + word.substring(i + 1);
                Vertex<String> newKeyVertex = new Vertex<>(wordAux);
                if (graph.addVertex(newKeyVertex)) {
                    // La palabra siempre va a coincidir, la añadimos
                    graph.addEdge(newKeyVertex, new Vertex<>(word), 0);
                }
            }

            for (Vertex<String> keyVertex : graph.getVertices()) {
                // Comprobamos char a char si son iguales (la clave "_ool" con "pool"
                String key = keyVertex.getValue();
                int underScorePos = key.indexOf('_');
                boolean areEqualWords = true;
                for (int i = 0; i < key.length(); i++) {
                    if (i == underScorePos) continue; // Si estamos en la barrabaja, no comprobamos si los caracteres son iguales
                    // Si ambos caracteres no coinciden, seteamos la flag a false y terminamos bucle.
                    if (word.charAt(i) != key.charAt(i)) {
                        areEqualWords = false;
                        break;
                    }
                }
                // Si son la misma palabra (teniendo en cuenta el comodin), lo añadimos
                if (areEqualWords) graph.addEdge(keyVertex, new Vertex<>(word), 0);
            }
        }

     */
}
