package java_project_package;

import java.util.Scanner;

public class FizzBuzz {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int number = scanner.nextInt();
		System.out.println("The number you entered is: "+number);
		if ((number%5 == 0) && (number%3 == 0))
			System.out.println('\n'+"FizzBuzz");
		else if (number%3 == 0)
			System.out.println('\n'+"Buzz");
		else if (number%5 == 0) 
			System.out.println('\n'+"Fizz");
		else
			System.out.println('\n'+"The value is not FizzBuzz and the number you entered is: "+number);
		scanner.close();
		
//		String input = "";
//		Scanner scanner = new Scanner(System.in);
//		while(!(input.equals("quit"))) {
//			System.out.println("Please enter input: ");
//			input = scanner.nextLine().toLowerCase();
//			System.out.println(input.toUpperCase());
//		}
	}

}