package week1;
import java.util.Scanner;


public class number10 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the quantity of the product:");
		double q = scanner.nextInt();
		
		System.out.println("Enter the price of the product:");
		double p = scanner.nextInt();
		
		double totalCost = q*p ;
		
		System.out.println("The Total cost is: "+ totalCost);

	}
}
