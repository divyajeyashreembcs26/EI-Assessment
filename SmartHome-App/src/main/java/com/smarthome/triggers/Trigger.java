package com.smarthome.triggers;


import com.smarthome.devices.Device;


public class Trigger {
private String condition;
private Device device;
private String action;


public Trigger(String condition, Device device, String action) {
this.condition = condition;
this.device = device;
this.action = action;
}


public String getCondition() { return condition; }
public Device getDevice() { return device; }
public String getAction() { return action; }
}

