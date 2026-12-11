package week2;

public class Task8 {

	public static void main(String[] args) {
		WashingMachine wm = new WashingMachine();
		
		wm.turnOn();
		wm.operate();
	}
}

abstract class Appliance{
	public void turnOn() {
		System.out.println("The Appliance is turning on...");
		
	}
	
	abstract void operate();
}

class WashingMachine extends Appliance{
	
	public void operate() {
		System.out.println("The Washing Machine have been started.");
	}
}
