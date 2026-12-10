package week2;

public class Task1 {

	public static void main(String[] args) {
		Car car1 = new Car();
		Vechile vec1 =  new Vechile();
		car1.start();
		vec1.start();
	}
}

class Vechile{
	void start() {
		System.out.println("This is a Vechile!");
	}
}

class Car extends Vechile{
	@Override
	void start(){
		System.out.println("This is a Car!");
	}
}
