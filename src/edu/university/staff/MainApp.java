package edu.university.staff;

public class MainApp {
    public static void main(String[] args) {

        // array bertipe Pegawai (polymorphism)
        Pegawai[] daftar = new Pegawai[3];

        daftar[0] = new Dosen("Pak Budi", 3000000, 10);
        daftar[1] = new StafAdministrasi("Siti", 2500000, 20);
        daftar[2] = new Dosen("Pak Andi", 3500000, 8);

        // tampilkan data
        for (Pegawai p : daftar) {
            System.out.println("Nama : " + p.getNama());
            System.out.println("Gaji : " + p.hitungGaji());
            System.out.println("----------------------");
        }
    }
}