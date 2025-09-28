package com.smarthome.devices;


public class DeviceFactory {
public static Device createDevice(String type, int id) {
switch(type.toLowerCase()) {
case "light": return new LightDevice(id);
case "thermostat": return new ThermostatDevice(id);
case "door": return new DoorLockDevice(id);
default: throw new IllegalArgumentException("Unknown device type: " + type);
}
}
}