package week1;
import java.util.Scanner;


public class number9 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the radius:");
		double r = scanner.nextInt();
		
		double area = Math.PI * r * r;
		
		System.out.println("The Area is: " + area);
	}
}

