package demo;

import graph.GraphPeta;

public class MainGraph {
    public static void main(String[] args) {
        GraphPeta peta = new GraphPeta();

        peta.tambahJalur("Praya", "Kopang", 14);
        peta.tambahJalur("Praya", "Jonggat", 10);
        peta.tambahJalur("Jonggat", "Kuripan", 12);
        peta.tambahJalur("Kuripan", "Mataram", 11);
        peta.tambahJalur("Kopang", "Narmada", 15);
        peta.tambahJalur("Narmada", "Mataram", 12);
        peta.tambahJalur("Jonggat", "Narmada", 14);

        System.out.println("=== Daftar Jalur ===");
        peta.cetakPeta();

        System.out.println("\n=== Hasil Pencarian ===");
        peta.cariRuteTerpendek("Praya", "Mataram");
    }
}
