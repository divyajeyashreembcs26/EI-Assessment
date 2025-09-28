package com.smarthome.triggers;


import com.smarthome.triggers.Trigger;
import java.util.ArrayList;
import java.util.List;


public class TriggerManager {
private List<Trigger> triggers = new ArrayList<>();


public void addTrigger(Trigger t) {
triggers.add(t);
System.out.println("Trigger added: " + t.getCondition() + " -> " + t.getAction());
}
}