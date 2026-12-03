package week1;

public class Rectangle {

	double width;
	double height;
	
	public Rectangle(double width, double height) {
		this.width = width;
		this.height = height;
		
	}
	
	@Override
	public String toString() {
		return "Rectangle's Height is " + width + 
				" &  Width is "+ height;
	}
}
