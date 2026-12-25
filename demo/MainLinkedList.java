package demo;

import linkedlist.GenshinArchon;

public class MainLinkedList {
    public static void main(String[] args) {
        GenshinArchon archonList = new GenshinArchon();

        archonList.append("Venti");
        archonList.append("Zhongli");
        archonList.append("Raiden Shogun");
        archonList.append("Nahida");
        archonList.append("Furina");
        archonList.append("Mavuika");

        System.out.println("=== Daftar Archon ===");
        archonList.display();

        System.out.println("\n=== Cari Archon ===");
        Object hasil = archonList.searchArchon("Zhongli");
        System.out.println("Hasil pencarian: " + hasil);

        System.out.println("\n=== Hapus Head & Tail ===");
        archonList.removeHead();
        archonList.removeTail();
        archonList.display();
    }
}
