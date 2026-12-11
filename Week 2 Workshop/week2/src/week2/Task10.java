package week2;

public class Task10 {

	public static void main(String[] args) {
		Duck duck = new Duck();
		
		duck.swim();
		duck.fly();
	}
}

interface Swimable{
	void swim();
}


interface Flyable1{
	void fly();
}

class Duck implements Swimable ,Flyable1{
	
	@Override
	public void swim() {
		System.out.println("Duck can swim");
	}
	
	@Override
	public void fly() {
		System.out.println("Duck can fly");
	}
}