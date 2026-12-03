package week1;
import java.util.Scanner;


public class number4 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the 1st side of the Triangle: ");
		double a = scanner.nextDouble();
		
		System.out.println("Enter the 2nd side of the Triangle: ");
		double b = scanner.nextDouble();
		
		System.out.println("Enter the 3rd side of the Triangle: ");
		double c = scanner.nextDouble();
		
		double semiPerimeter = (a+b+c)/2;
		
		double area = Math.sqrt(semiPerimeter*(semiPerimeter-a)*(semiPerimeter-b)*(semiPerimeter-c));
		
		System.out.println("The area of the triangle is: "+ area);
	}
}
