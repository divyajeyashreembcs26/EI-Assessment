package com.smarthome.app;


// Initialize devices using Factory
Device light = DeviceFactory.createDevice("light", 1);
Device thermostat = DeviceFactory.createDevice("thermostat", 2);
Device door = DeviceFactory.createDevice("door", 3);


hub.registerDevice(light);
hub.registerDevice(thermostat);
hub.registerDevice(door);


Scanner scanner = new Scanner(System.in);
boolean exit = false;
while(!exit) {
System.out.println("=== Smart Home Menu ===");
System.out.println("1. Turn Device On");
System.out.println("2. Turn Device Off");
System.out.println("3. Set Schedule");
System.out.println("4. Add Trigger");
System.out.println("5. Show Status");
System.out.println("0. Exit");
System.out.print("Choose: ");
String choice = scanner.nextLine().trim();
try {
switch(choice){
case "1":
System.out.print("Device ID: ");
int idOn = Integer.parseInt(scanner.nextLine());
proxy.turnOn(idOn);
break;
case "2":
System.out.print("Device ID: ");
int idOff = Integer.parseInt(scanner.nextLine());
proxy.turnOff(idOff);
break;
case "3":
System.out.println("Scheduling feature (simplified for demo)");
break;
case "4":
System.out.println("Trigger feature (simplified for demo)");
break;
case "5":
hub.showStatus();
break;
case "0":
exit = true;
break;
default:
System.out.println("Unknown choice");
}
} catch(Exception e){
System.out.println("Error: " + e.getMessage());
}
}
}
}