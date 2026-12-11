package week2;

public class Task7 {

	public static void main(String[] args) {
		Circle circle = new Circle(12);
		Rectangle rectangle = new Rectangle(12,14);
		
		circle.area();
		rectangle.area();
	}
} 


abstract class Shape{
	abstract void area();
	
}

class Circle extends Shape{
	
	private double radius;
	
	public Circle(double radius) {
		this.radius = radius;
	}
	
	@Override
	public void area() {
		double area = Math.PI * radius * radius;
		
		System.out.println("Area of a circle: "+ area);
	}
}

class Rectangle extends Shape{
	
	private double length;
	private double width;
	
	public Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}
	@Override
	public void area() {
		double area = length * width;
		System.out.println("Area of a rectangle is: "+ area);

	}
}