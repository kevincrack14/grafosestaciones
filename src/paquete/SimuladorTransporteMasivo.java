/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete;

import java.util.*;

/**
 * Simulador de un sistema de transporte masivo usando grafos ponderados.
 * - Cada estación es un nodo.
 * - Cada conexión tiene un tiempo asociado en minutos.
 * - Se usa Dijkstra para hallar la ruta más rápida entre dos estaciones.
 */
public class SimuladorTransporteMasivo {

    static class Grafo {
        private final Map<String, List<Arista>> adj = new HashMap<>();

        static class Arista {
            String destino;
            int tiempo;
            Arista(String d, int t) { destino = d; tiempo = t; }
        }

        public void agregarEstacion(String e) {
            adj.putIfAbsent(e, new ArrayList<>());
        }

        public void agregarConexion(String a, String b, int tiempo) {
            agregarEstacion(a);
            agregarEstacion(b);
            adj.get(a).add(new Arista(b, tiempo));
            adj.get(b).add(new Arista(a, tiempo));
        }

        /** Dijkstra: retorna lista con la ruta óptima */
        public List<String> rutaOptima(String inicio, String fin) {
            Map<String, Integer> dist = new HashMap<>();
            Map<String, String> prev = new HashMap<>();
            PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

            for (String est : adj.keySet()) dist.put(est, Integer.MAX_VALUE);
            dist.put(inicio, 0);
            pq.add(inicio);

            while (!pq.isEmpty()) {
                String actual = pq.poll();
                if (actual.equals(fin)) break;

                for (Arista ar : adj.get(actual)) {
                    int nd = dist.get(actual) + ar.tiempo;
                    if (nd < dist.get(ar.destino)) {
                        dist.put(ar.destino, nd);
                        prev.put(ar.destino, actual);
                        pq.add(ar.destino);
                    }
                }
            }

            List<String> ruta = new ArrayList<>();
            String curr = fin;
            while (curr != null) {
                ruta.add(curr);
                curr = prev.get(curr);
            }
            Collections.reverse(ruta);
            return ruta;
        }

        public int tiempoRuta(List<String> ruta) {
            int total = 0;
            for (int i = 0; i < ruta.size()-1; i++) {
                String a = ruta.get(i), b = ruta.get(i+1);
                for (Arista ar : adj.get(a)) if (ar.destino.equals(b)) total += ar.tiempo;
            }
            return total;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Grafo g = new Grafo();

        // --- Crear sistema con mínimo 15 estaciones ---
        String[] estaciones = {
            "Central", "Norte", "Sur", "Este", "Oeste",
            "Parque", "Museo", "CentroComercial", "Universidad", "Estadio",
            "Hospital", "Aeropuerto", "Terminal", "Industrial", "Residencial"
        };

        for (String e : estaciones) g.agregarEstacion(e);

        // Conexiones (tiempos en minutos)
        g.agregarConexion("Central", "Norte", 6);
        g.agregarConexion("Central", "Sur", 5);
        g.agregarConexion("Central", "Este", 7);
        g.agregarConexion("Central", "Oeste", 6);
        g.agregarConexion("Norte", "Parque", 4);
        g.agregarConexion("Sur", "Industrial", 6);
        g.agregarConexion("Este", "Universidad", 5);
        g.agregarConexion("Oeste", "CentroComercial", 5);
        g.agregarConexion("Parque", "Estadio", 3);
        g.agregarConexion("Estadio", "Hospital", 4);
        g.agregarConexion("Hospital", "Terminal", 7);
        g.agregarConexion("Terminal", "Aeropuerto", 8);
        g.agregarConexion("Industrial", "Residencial", 5);
        g.agregarConexion("Residencial", "Museo", 6);
        g.agregarConexion("Museo", "CentroComercial", 4);

        System.out.println("\n=== SIMULADOR DE TRANSPORTE MASIVO ===\n");
        System.out.println("Estaciones disponibles:");
        for (String e : estaciones) System.out.println("- " + e);

        System.out.print("\nIngrese estación de origen: ");
        String origen = sc.nextLine();
        System.out.print("Ingrese estación de destino: ");
        String destino = sc.nextLine();

        List<String> ruta = g.rutaOptima(origen, destino);
        int tiempo = g.tiempoRuta(ruta);

        System.out.println("\nRuta óptima (mínimo tiempo): ");
        for (String r : ruta) System.out.print(r + " -> ");
        System.out.println("FIN");

        System.out.println("Tiempo total: " + tiempo + " minutos");
    }
}

