package com.smarthome.scheduler;


import java.util.ArrayList;
import java.util.List;


public class Scheduler {
private List<Schedule> schedules = new ArrayList<>();


public void addSchedule(Schedule s) {
schedules.add(s);
System.out.println("Scheduled: " + s.getAction() + " on device " + s.getDevice().getId() + " at " + s.getTime());
}
}