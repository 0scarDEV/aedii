package es.uvigo.esei.aed2.activity8;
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

import java.util.*;

import es.uvigo.esei.aed2.map.HashMap;
import es.uvigo.esei.aed2.graph.AdjacencyList;
import es.uvigo.esei.aed2.graph.Edge;
import es.uvigo.esei.aed2.graph.Graph;
import es.uvigo.esei.aed2.graph.Vertex;
import es.uvigo.esei.aed2.map.Map;

public class GreedyAlgorithm {

    // Exercise 1
    public static <T> Graph<T, Integer> traveller(Graph<T, Integer> graph, Vertex<T> vertex) {
        Graph<T, Integer> grafoResultado = new AdjacencyList<>();
        Vertex<T> ciudadActual = vertex;
        Set<Vertex<T>> ciudadesPorVisitar = graph.getVertices();
        ciudadesPorVisitar.remove(ciudadActual);

        while (!ciudadesPorVisitar.isEmpty()) {
            Edge<T, Integer> viaje = getProximoViaje(ciudadActual, ciudadesPorVisitar, graph.getEdges());
            grafoResultado.addVertex(viaje.getSource());
            grafoResultado.addVertex(viaje.getTarget());
            grafoResultado.addEdge(viaje.getSource(), viaje.getTarget(), viaje.getLabel());
            ciudadActual = viaje.getTarget();
            ciudadesPorVisitar.remove(ciudadActual);
        }
        return grafoResultado;
    }

    private static <T> Edge<T, Integer> getProximoViaje(Vertex<T> origen, Set<Vertex<T>> vertices, Set<Edge<T, Integer>> viajes) {
        int distanciaMasCercana = Integer.MAX_VALUE;
        Edge<T, Integer> proximoViaje = null;

        for (Edge<T, Integer> v : viajes) {
            // Si no es el mismo vertice y además el vertice destino está en los vertices por visitar, no lo considero
            if (v.getSource().equals(origen) && vertices.contains(v.getTarget())) {
                if (v.getLabel() < distanciaMasCercana) {
                    distanciaMasCercana = v.getLabel();
                    proximoViaje = v;
                }
            }
        }

        return proximoViaje;
    }

    // Exercise 2
    public static <T> Graph<T, Integer> prim(Graph<T, Integer> graph, Vertex<T> vertex) {
        Graph<T, Integer> grafoResultado = new AdjacencyList<>();
        Vertex<T> ciudadActual = vertex;
        Set<Vertex<T>> ciudadesPorVisitar = graph.getVertices();
        Set<Vertex<T>> visitados = new java.util.HashSet<>();
        visitados.add(ciudadActual);
        ciudadesPorVisitar.remove(ciudadActual);

        while (!ciudadesPorVisitar.isEmpty()) {
            Edge<T, Integer> viaje = getProximoViajePrim(visitados, ciudadesPorVisitar, graph.getEdges());
            grafoResultado.addVertex(viaje.getSource());
            grafoResultado.addVertex(viaje.getTarget());
            grafoResultado.addEdge(viaje.getSource(), viaje.getTarget(), viaje.getLabel());
            ciudadActual = viaje.getTarget();
            ciudadesPorVisitar.remove(ciudadActual);
            visitados.add(ciudadActual);
        }
        return grafoResultado;
    }

    private static <T> Edge<T, Integer> getProximoViajePrim(Set<Vertex<T>> visitados, Set<Vertex<T>> vertices, Set<Edge<T, Integer>> viajes) {
        int distanciaMasCercana = Integer.MAX_VALUE;
        Edge<T, Integer> proximoViaje = null;
        for (Vertex<T> origen : visitados) {
            for (Edge<T, Integer> v : viajes) {
                // Si no es el mismo vertice y además el vertice destino esta en los vertices por visitar, no lo considero
                if (v.getSource().equals(origen) && vertices.contains(v.getTarget())) {
                    if (v.getLabel() < distanciaMasCercana) {
                        distanciaMasCercana = v.getLabel();
                        proximoViaje = v;
                    }
                }
            }
        }
        return proximoViaje;
    }

    // Exercise 3
    public static <T> Map<Vertex<T>, Integer> dijkstra(Graph<T, Integer> graph, Vertex<T> vertex) {
        Map<Vertex<T>, Integer> porVisitar = new HashMap<>();
        graph.getVertices().forEach(v -> porVisitar.add(v, Integer.MAX_VALUE));
        porVisitar.add(vertex, Integer.MAX_VALUE);

        Iterator<Vertex<T>> itKeys = porVisitar.getKeys().iterator();
        while (!itKeys.hasNext()) {
            for (Vertex<T> vAdyacente : graph.getAdjacentsVertex(vertex)) {
                if (porVisitar.getKeys().contains(vAdyacente)) {
                    Edge<T, Integer> arista = null;
                    for (Edge<T, Integer> e : graph.getEdges()) {
                        if (e.getTarget() == vAdyacente && e.getSource() == vertex) {
                            arista = e;
                            break;
                        }
                    }

                    int nuevaDistancia = porVisitar.get(vertex) + arista.getLabel();
                    // Si la nueva distancia es menor, actualizo el mapa
                    if (nuevaDistancia < porVisitar.get(vAdyacente)) {
                        porVisitar.add(vAdyacente, nuevaDistancia);
                    }
                }
            }
            porVisitar.remove(vertex);
            vertex = itKeys.next();
        }

        return porVisitar;
    }

    // Exercise 4
    public static <T> Map<Vertex<T>, String> colourMap(Graph<T, Integer> graph, String[] colours) {
        Set<Vertex<T>> porVisitar = graph.getVertices();
        HashMap<Vertex<T>, String> mapaColores = new HashMap<>();

        for (Vertex<T> v : porVisitar) {
            String colorAsignado = selectColour(mapaColores, v, graph, colours);
            mapaColores.add(v, colorAsignado);
        }

        return mapaColores;
    }

    private static <T> String selectColour(Map<Vertex<T>, String> mapOfColours, Vertex<T> vertex, Graph<T, Integer> graph, String[] colours) {
        Set<Vertex<T>> vertexadj = graph.getAdjacentsVertex(vertex);
        ArrayList<String> adjColours = new ArrayList<>();
        String colorv = colours[0];
        for (Vertex<T> v : vertexadj) {
            adjColours.add(mapOfColours.get(v));
        }
        for (int i = 0; i < colours.length; i++) {
            if (!adjColours.contains(colorv)) return colorv;
            else if (adjColours.contains(colorv) && i < colours.length - 1) colorv = colours[i + 1];
        }
        return colorv;
    }

    // Exercise 5
    public static Map<Integer, Integer> giveChange(int amountReturned, Map<Integer, Integer> changeAvailable) {
        HashMap<Integer, Integer> aDevolver = new HashMap<>();
        int importeDevuelto = 0;

        while (importeDevuelto < amountReturned) {
            Integer billeteSeleccionado = seleccionBillete(amountReturned - importeDevuelto, changeAvailable);
            if (billeteSeleccionado == 0) return new HashMap<>(); // Si no hay billetes disponibles, devuelvo un mapa vacío.


            int cantidadBilletesNecesaria = (amountReturned - importeDevuelto) / billeteSeleccionado;
            int cantidadBilletesDisponibles = changeAvailable.get(billeteSeleccionado);
            if (cantidadBilletesDisponibles < cantidadBilletesNecesaria) {
                cantidadBilletesNecesaria = cantidadBilletesDisponibles;
            }

            aDevolver.add(billeteSeleccionado, cantidadBilletesNecesaria);
            importeDevuelto += billeteSeleccionado * cantidadBilletesNecesaria;
            changeAvailable.add(billeteSeleccionado, cantidadBilletesDisponibles - cantidadBilletesNecesaria);
        }

        return aDevolver;
    }

    private static Integer seleccionBillete(int importeADevolver, Map<Integer, Integer> billetesDisponibles) {
        for (Integer billete : billetesDisponibles.getKeys()) {
            if (billete <= importeADevolver && billetesDisponibles.get(billete) > 0) {
                return billete;
            }
        }
        return 0;
    }

    // Exercise 6
    public static Set<String> burnCD(int maximumCapacity, Map<String, Integer> espacePrograms) {
        Set<String> programas = espacePrograms.getKeys();
        Iterator<String> it = programas.iterator();

        while (it.hasNext()) {
            String programa = it.next();
            int espacioPrograma = espacePrograms.get(programa);
            if (espacioPrograma > maximumCapacity) {
                it.remove();
            } else {
                maximumCapacity -= espacioPrograma;
            }
        }

        return programas;
    }

    // Exercise 7
    public static Map<String, Integer> fillRucksack(
        int maxVolume, Map<String, Integer> amounts, Map<String, Integer> volumes
    ) {
        Map<String, Integer> mochila = new HashMap<>();
        int volOcupado = 0;

        while (volOcupado < maxVolume) {
            String objAincluir = selectObjeto(maxVolume - volOcupado, amounts, volumes);

            // Si no se encontró ningún objeto que incluir, no se va a poder llenar más la mochila
            if (objAincluir == null) break; // en este caso, = return mochila;

            // Si se encontró, lo metemos a la mochila.
            int volObj = volumes.get(objAincluir);
            int numObjetosTotal = amounts.get(objAincluir);
            int cantObj = (maxVolume - volOcupado) / volObj;

            if (cantObj > numObjetosTotal) cantObj = numObjetosTotal;
            mochila.add(objAincluir, cantObj);
            volOcupado += cantObj * volObj;
            amounts.add(objAincluir, numObjetosTotal - cantObj);
        }

        return mochila;
    }

    private static String selectObjeto(int volDisponible, Map<String, Integer> cantidades, Map<String, Integer> volumes) {
        String obj = null;
        int volObj = 0;

        for (String nombreObj : cantidades.getKeys()) {
            int volumen = volumes.get(nombreObj);
            int cantidad = cantidades.get(nombreObj);
            // Es lo suficientemente pequeño, hay unidades y es el más grande hasta ahora
            if (volumen <= volDisponible && cantidad > 0 && volumen > volObj) {
                volObj = volumen;
                obj = nombreObj;
            }
        }

        return obj;
    }

    // Exercise 8
    public static Map<Vertex<String>, String> examSchedule(Graph<String, Integer> graph, String[] daysWeek) {
        Map<Vertex<String>, String> calendario = new HashMap<>();

        for (Vertex<String> asignatura : graph.getVertices()) {
            String diaSeleccionado = selectDay(calendario, asignatura, graph, daysWeek);
            calendario.add(asignatura, diaSeleccionado);
        }

        return calendario;
    }

    private static String selectDay(Map<Vertex<String>, String> calendario, Vertex<String> asignatura, Graph<String, Integer> graph, String[] daysWeek) {
        Set<Vertex<String>> asignaturasAdyacentes = graph.getAdjacentsVertex(asignatura);
        ArrayList<String> diasOcupados = new ArrayList<>();
        asignaturasAdyacentes.remove(asignatura);
        for (Vertex<String> v : asignaturasAdyacentes) {
            if (calendario.getKeys().contains(v)) {
                diasOcupados.add(calendario.get(v));
            }
        }
        String diaAsignado = daysWeek[0];
        for (String s : daysWeek) {
            diaAsignado = s;
            if (!diasOcupados.contains(diaAsignado)) return diaAsignado;
        }
        return diaAsignado;
    }

    // Exercise 9
    public static Set<String> plannerActivities(List<Activity> listActivities) {
        Set<String> planActividades = new HashSet<>();
        int horaActual = 0;

        // Un día tiene 24hrs
        while (horaActual <= 24) {
            Activity actividadSeleccionada = seleccionarActividad(listActivities, horaActual);
            if (actividadSeleccionada == null) break; // No hay más actividades que seleccionar
            planActividades.add(actividadSeleccionada.getNomActivity());
            horaActual = actividadSeleccionada.getEnd();
        }

        return planActividades;
    }


    // Como se quiere ir al mayor número de actividades posibles, se quiere seleccionar la que termine antes.
    private static Activity seleccionarActividad(List<Activity> listaActividades, int horaActual) {
        Activity actividadSeleccionada = null;
        int finalMasTemprano = Integer.MAX_VALUE; // o 25, un dia tiene 24hrs

        for (Activity act : listaActividades) {
            if (act.getStart() >= horaActual && act.getEnd() < finalMasTemprano) {
                finalMasTemprano = act.getEnd();
                actividadSeleccionada = act;
            }
        }

        return actividadSeleccionada;
    }

    // VERSIÓN DOS
    public static Set<String> plannerActivitiesV2(List<Activity> listActivities) {
        Set<String> planActividades = new HashSet<>();
        int horaActual;

        while (!listActivities.isEmpty()) {
            // Aquí la actividad seleccionada no puede ser null porque la lista no está vacía
            Activity actividadSeleccionada = seleccionarActividadV2(listActivities);

            // Añado la actividad seleccionada al plan
            planActividades.add(actividadSeleccionada.getNomActivity());
            horaActual = actividadSeleccionada.getEnd();

            // Elimino las actividades imposibles
            // Una versión menos eficiente sería añadir todas las actividades a eliminar a un conjunto y luego eliminarlas todas de golpe o recorrer esa lista para eliminarla.
            Iterator<Activity> iterator = listActivities.iterator();
            while (iterator.hasNext()) {
                Activity act = iterator.next();
                if (act.getStart() < horaActual) {
                    iterator.remove();
                }
            }
        }

        return planActividades;
    }

    private static Activity seleccionarActividadV2(List<Activity> listaActividades) {
        Activity actividadSeleccionada = null;
        int finalMasTemprano = Integer.MAX_VALUE; // o 25, un dia tiene 24hrs

        for (Activity act : listaActividades) {
            // Aquí no hace falta comprobar que la actividad empieza después de la hora actual, porque las actividades imposibles ya se han eliminado
            if (act.getEnd() < finalMasTemprano) {
                finalMasTemprano = act.getEnd();
                actividadSeleccionada = act;
            }
        }

        return actividadSeleccionada;
    }
}

