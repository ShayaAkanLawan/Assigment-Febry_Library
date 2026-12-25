package graph;

import java.util.*;

public class GraphPeta {
    private final Map<String, List<Edge>> adjList = new HashMap<>();

    public void tambahJalur(String asal, String tujuan, int jarakKm) {
        adjList.putIfAbsent(asal, new ArrayList<>());
        adjList.putIfAbsent(tujuan, new ArrayList<>());

        // Graf tidak berarah (dua arah)
        adjList.get(asal).add(new Edge(tujuan, jarakKm));
        adjList.get(tujuan).add(new Edge(asal, jarakKm));
    }

    public void cetakPeta() {
        for (Map.Entry<String, List<Edge>> entry : adjList.entrySet()) {
            System.out.print(entry.getKey() + " -> ");
            List<String> tetangga = new ArrayList<>();
            for (Edge e : entry.getValue()) {
                tetangga.add(e.getTujuan() + " (" + e.getJarakKm() + " km)");
            }
            System.out.println(String.join(", ", tetangga));
        }
    }

    public void cariRuteTerpendek(String mulai, String target) {
        Map<String, Integer> jarak = new HashMap<>();
        Map<String, String> sebelumnya = new HashMap<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getJarakKm));

        for (String node : adjList.keySet()) {
            jarak.put(node, Integer.MAX_VALUE);
        }

        if (!jarak.containsKey(mulai) || !jarak.containsKey(target)) {
            System.out.println("Titik asal atau tujuan tidak ada di peta.");
            return;
        }

        jarak.put(mulai, 0);
        pq.offer(new Edge(mulai, 0));

        while (!pq.isEmpty()) {
            Edge saatIni = pq.poll();
            String lokasi = saatIni.getTujuan();

            if (lokasi.equals(target)) break;

            for (Edge tetangga : adjList.getOrDefault(lokasi, List.of())) {
                int jarakBaru = jarak.get(lokasi) + tetangga.getJarakKm();
                if (jarakBaru < jarak.get(tetangga.getTujuan())) {
                    jarak.put(tetangga.getTujuan(), jarakBaru);
                    sebelumnya.put(tetangga.getTujuan(), lokasi);
                    pq.offer(new Edge(tetangga.getTujuan(), jarakBaru));
                }
            }
        }

        if (jarak.get(target) == Integer.MAX_VALUE) {
            System.out.println("Rute dari " + mulai + " ke " + target + " tidak ditemukan.");
            return;
        }

        List<String> rute = new ArrayList<>();
        for (String at = target; at != null; at = sebelumnya.get(at)) {
            rute.add(at);
        }
        Collections.reverse(rute);

        System.out.println("Rute terpendek: " + String.join(" -> ", rute));
        System.out.println("Total jarak   : " + jarak.get(target) + " km");
    }
}
