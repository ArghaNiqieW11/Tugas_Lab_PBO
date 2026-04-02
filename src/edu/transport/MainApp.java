package edu.transport;

public class MainApp {
    public static void main(String[] args) {

        Mobil mobil = new Mobil("Toyota", 150);
        Motor motor = new Motor("Honda", 120);

        double jarak = 120;

        System.out.println("Mobil (" + mobil.nama + ")");
        System.out.println("Waktu tempuh: " + mobil.hitungWaktuTempuh(jarak) + " jam");

        System.out.println("----------------------");

        System.out.println("Motor (" + motor.nama + ")");
        System.out.println("Waktu tempuh: " + motor.hitungWaktuTempuh(jarak) + " jam");
    }
}