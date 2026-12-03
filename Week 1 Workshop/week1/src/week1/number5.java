package week1;
import java.util.Scanner;

public class number5 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the length of the the square: ");
		double l = scanner.nextDouble();
		
		double area = Math.pow(l, 2);
		
		System.out.println("The area of the square having sides "+ l + " is "+ area);
		
		
	}
}
