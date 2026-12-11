package week2;

public class Task4 {
	
	public static void main(String[] args) {
		Eagle eagle = new Eagle();
		
		eagle.eat();
		eagle.fly();
	}
}


interface Flyable{
	 void fly();
	
}


class Bird implements Flyable{
	
	@Override
	public void fly() {
		System.out.println("Bird is Flying");

	}
}

class Animal1{
	void eat(){
		System.out.println("Animal is Eating");
	}
}

class Eagle extends Animal1 implements Flyable{
	
	@Override
    public void fly() {
        System.out.println("Eagle soars high in the sky");
    }
}