package week1;
import java.util.Scanner;

public class number6 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the temperature in Celcius:");
		double c = scanner.nextDouble();
		
		double f = c * 9/5 + 32;
		
		System.out.println("The Fahrenheit conversion of "+c+"°C is "+f+"°F");
		
		
		
	}
}
