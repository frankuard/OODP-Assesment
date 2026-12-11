package week2;

public class Task3 {

	public static void main(String[] args) {
		Dog dog1 = new Dog();
		Cat cat1 = new Cat();
		
		dog1.sound();
		cat1.sound();
	}
}

class Animal{
	void sound() {
		System.out.println("Any sound tbh");
		
	}
}

class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Bark! Bark!");
	}
}

class Cat extends Animal{
	@Override
	void sound() {
		System.out.println("Meow! Meow!");
	}
}
