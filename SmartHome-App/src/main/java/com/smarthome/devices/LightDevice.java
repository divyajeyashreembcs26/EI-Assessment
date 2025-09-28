package com.smarthome.devices;


public class LightDevice extends Device {
public LightDevice(int id) {
super(id, "light");
}


@Override
public void turnOn() {
status = true;
System.out.println("Light " + id + " turned ON");
}


@Override
public void turnOff() {
status = false;
System.out.println("Light " + id + " turned OFF");
}


@Override
public String getStatus() {
return "Light " + id + " is " + (status ? "ON" : "OFF");
}
}