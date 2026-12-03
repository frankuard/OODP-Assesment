package week1;
import java.util.Scanner;


public class number7 {

	public static void main(String[] args ) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the Principle Amount:");
		double p = scanner.nextDouble();
		
		System.out.println("Enter the Rate of Interest:");
		double r = scanner.nextDouble();
		
		System.out.println("Enter the Time Period:");
		double t = scanner.nextDouble();
		
		double interest = (p*t*r)/100;
		
		System.out.println("The interest Amount is: "+ interest);
		
		
	}
}
