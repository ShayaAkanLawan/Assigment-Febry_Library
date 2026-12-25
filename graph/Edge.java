package graph;

public class Edge {
    private final String tujuan;
    private final int jarakKm;

    public Edge(String tujuan, int jarakKm) {
        this.tujuan = tujuan;
        this.jarakKm = jarakKm;
    }

    public String getTujuan() {
        return tujuan;
    }

    public int getJarakKm() {
        return jarakKm;
    }
}
