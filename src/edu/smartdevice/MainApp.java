package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {

        SmartWatch sw = new SmartWatch();

        // isi baterai
        sw.chargeBattery(50);
        sw.chargeBattery(60); // harus mentok di 100

        // koneksi wifi
        sw.connectWifi("WiFi_Rumah");

        // tampilkan status
        System.out.println("Battery Level: " + sw.getBatteryLevel() + "%");
        System.out.println("Connected: " + sw.isConnected());
    }
}