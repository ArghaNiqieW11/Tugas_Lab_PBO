package edu.smartdevice;

public class SmartWatch implements Rechargeable, Connectable {

    private int batteryLevel;
    private boolean connected;
    private String ssid;

    // constructor
    public SmartWatch() {
        this.batteryLevel = 0;
        this.connected = false;
        this.ssid = "";
    }

    // implement Rechargeable
    @Override
    public void chargeBattery(int menit) {
        batteryLevel += menit;
        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // implement Connectable
    @Override
    public void connectWifi(String ssid) {
        if (ssid != null && !ssid.isEmpty()) {
            this.connected = true;
            this.ssid = ssid;
        }
    }

    @Override
    public boolean isConnected() {
        return connected;
    }
}