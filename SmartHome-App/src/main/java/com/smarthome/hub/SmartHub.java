package com.smarthome.hub;


import com.smarthome.devices.Device;
import java.util.ArrayList;
import java.util.List;


public class SmartHub {
private List<Device> devices = new ArrayList<>();


public void registerDevice(Device device) {
devices.add(device);
System.out.println("Device registered: " + device.getType() + " " + device.getId());
}


public Device getDeviceById(int id) {
return devices.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
}


public void notifyAllDevices(String message) {
for(Device d : devices) {
System.out.println("[Notification to " + d.getType() + " " + d.getId() + "] " + message);
}
}


public void showStatus() {
for(Device d : devices) {
System.out.println(d.getStatus());
}
}
}

