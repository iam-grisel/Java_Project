package java_project_package;

import java.awt.Point;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Scanner;

public class TutorialOne {

	public static void main(String[] args) {

	String string = new String ("ABC");
	System.out.println(string.replace("C", "a"));
	System.out.println(string+ "\n");
	
	double a = (double)10/(double)3;
	System.out.println(a+ "\n");
	
	int x = 1;
	x = x + 2;
	x += 2;
	System.out.println(x+ "\n");
	
	NumberFormat currency = NumberFormat.getCurrencyInstance();
	String format = currency.format(129990.89);
	System.out.println(format+ "\n");
	
	String percentage = NumberFormat.getPercentInstance().format(0.2); //Method chaining is used here.
	System.out.println(percentage);
	
	Scanner scanner1 = new Scanner(System.in);//System.in is a field of the System class of java for accepting inputs.
	System.out.print("Enter your age: ");
	int age = (int)scanner1.nextDouble();//nextDouble returns double value read by the scanner, but here I stored that to int type.
	age += 10;
	System.out.println("His age is your age + 10, that is: "+age+"\n");
	Scanner scanner2 = new Scanner(System.in);
	System.out.print("Enter your name: ");
	String name = scanner2.nextLine();//nextLine returns string with spaces read by the scanner.
	System.out.println("Your name is: "+name+"\n");
	Scanner scanner3 = new Scanner(System.in);
	System.out.print("Enter your description: ");
	String description = scanner3.nextLine().trim();//Method chaining is used. And trim() trims spaces after and before the i/p.
	System.out.print("The description is: "+description+"\n");
	}
}