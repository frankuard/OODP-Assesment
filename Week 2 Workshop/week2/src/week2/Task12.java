package week2;

public class Task12 {

	public static void main(String[] args) {
		
		C c = new C();
		
		c.show();
	}
}

interface A{
	default void show() {
		System.out.println("Interface A is showing");
	}
}

interface B{
	default void show() {
		System.out.println("Interface B is showing");
	}
}
class C implements A, B{
	
	@Override
	public void show() {
		A.super.show();
		B.super.show();
	}
}