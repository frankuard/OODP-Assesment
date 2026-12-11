package week2;

public class Task6 {

	public static void main(String[] args) {
		
		Car1 car = new Car1();
		
		car.start();
	}
}


class Vechile1{
	void start() {
		System.out.println("Vechile is starting!");
	}
}

class Car1 extends Vechile1{
	
	@Override
	void start() {
		super.start();
		System.out.println("Car is starting!");
	}
	
}
