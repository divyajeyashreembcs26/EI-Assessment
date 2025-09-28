package com.smarthome.scheduler;


import com.smarthome.devices.Device;


public class Schedule {
private Device device;
private String time;
private String action;


public Schedule(Device device, String time, String action) {
this.device = device;
this.time = time;
this.action = action;
}


public Device getDevice() { return device; }
public String getTime() { return time; }
public String getAction() { return action; }
}