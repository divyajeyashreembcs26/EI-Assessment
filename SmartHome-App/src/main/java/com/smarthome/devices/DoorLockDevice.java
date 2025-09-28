package com.smarthome.devices;


public class DoorLockDevice extends Device {
public DoorLockDevice(int id) {
super(id, "door");
this.status = true; // locked by default
}


@Override
public void turnOn() {
status = false; // unlocked
System.out.println("Door " + id + " UNLOCKED");
}


@Override
public void turnOff() {
status = true; // locked
System.out.println("Door " + id + " LOCKED");
}


@Override
public String getStatus() {
return "Door " + id + " is " + (status ? "LOCKED" : "UNLOCKED");
}
}