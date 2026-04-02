package edu.university.staff;

public class Pegawai {
    protected String nama;
    protected double gajiPokok;

    // constructor
    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // method default
    public double hitungGaji() {
        return gajiPokok;
    }

    // getter
    public String getNama() {
        return nama;
    }
}