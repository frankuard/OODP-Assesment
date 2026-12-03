package week1;
import java.util.Scanner;


public class number8 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the 1st integer:");
		int a = scanner.nextInt();
		
		System.out.println("Enter the 2nd integer:");
		int b = scanner.nextInt();
		
		int add = a +b ;
		int sub = a - b ;
		int multiply = a * b ;
		int divide = a/b ;
		
		System.out.println("The Addition of "+ a +" and "+b+" is: "+ add);
		System.out.println("The Subtraction of "+ a +" and "+b+" is: "+ sub);
		System.out.println("The Multiplication of "+ a +" and "+b+" is: "+ multiply);
		System.out.println("The Division of "+ a +" and "+b+" is: "+ divide);

	}
}
