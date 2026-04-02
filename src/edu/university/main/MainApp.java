package edu.university.main;

import edu.university.model.Mahasiswa;

public class MainApp {
    public static void main(String[] args) {

        // BUAT OBJEK
        Mahasiswa m1 = new Mahasiswa("001", "Andi", 3.7);
        Mahasiswa m2 = new Mahasiswa("002", "Budi", 3.2);
        Mahasiswa m3 = new Mahasiswa("003", "Citra", 2.8);

        // MASUKKAN KE ARRAY
        Mahasiswa[] daftar = {m1, m2, m3};

        // TAMPILKAN DATA
        for (Mahasiswa m : daftar) {
            System.out.println("NIM   : " + m.getNim());
            System.out.println("Nama  : " + m.getNama());
            System.out.println("IPK   : " + m.getIpk());
            System.out.println("Kategori : " + m.getKategoriIPK());
            System.out.println("----------------------");
        }
    }
}