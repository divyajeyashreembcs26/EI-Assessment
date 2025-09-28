package com.smarthome.hub;


import com.smarthome.devices.Device;


public class DeviceProxy {
private SmartHub hub;


public DeviceProxy(SmartHub hub) {
this.hub = hub;
}


public void turnOn(int deviceId) {
Device d = hub.getDeviceById(deviceId);
if(d != null) d.turnOn();
else System.out.println("Device not found");
}


public void turnOff(int deviceId) {
Device d = hub.getDeviceById(deviceId);
if(d != null) d.turnOff();
else System.out.println("Device not found");
}
}