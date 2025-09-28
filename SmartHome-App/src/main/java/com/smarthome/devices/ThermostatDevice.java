package com.smarthome.devices;


public class ThermostatDevice extends Device {
private double temperature;


public ThermostatDevice(int id) {
super(id, "thermostat");
this.temperature = 70;
}


public void setTemperature(double temperature) {
this.temperature = temperature;
System.out.println("Thermostat " + id + " temperature set to " + temperature);
}


public double getTemperature() { return temperature; }


@Override
public void turnOn() {
status = true;
System.out.println("Thermostat " + id + " turned ON");
}


@Override
public void turnOff() {
status = false;
System.out.println("Thermostat " + id + " turned OFF");
}


@Override
public String getStatus() {
return "Thermostat " + id + " is " + (status ? "ON" : "OFF") + ", Temp: " + temperature;
}
}