package java_project_package;

import java.text.NumberFormat;
import java.util.Scanner;

public class MortgageCalculator {

	public static void main(String[] args) {
	final byte monthsOfYear = 12;
	final byte percentatge = 100;
	double principalAmount = 0;
	float annualInterest = 0;
	short years = 0;
	Scanner scanner = new Scanner(System.in);
	while (true){
		System.out.print("Enter the principal amount b/w 1k to 1000k: ");
		principalAmount = scanner.nextDouble();
		if ((principalAmount<1000) || (principalAmount>1000000))
		continue;
		if ((principalAmount>=1000) && (principalAmount<=1000000))
		break;
	}
	while(true) {
		System.out.print("Enter the annual interest b/w 0 to 30: ");
		annualInterest = scanner.nextFloat();
		if ((annualInterest<0) || (annualInterest>30))
		continue;
		if ((annualInterest>=0) && (annualInterest<=30))
		break;	
	}
	
	while(true){
		System.out.print("Enter the period(in years b/w 1 to 30): ");
		years = scanner.nextShort();
		if ((years<=0) || (years>30))
			continue;
		if ((years>0) && (years<30))
			break;
	}
	System.out.println();
	System.out.println("The principal amount you entered is: "+principalAmount);
	float monthlyInterest = (annualInterest/percentatge/monthsOfYear);
	String monthlyInterestPercentage = NumberFormat.getPercentInstance().format(monthlyInterest);
	System.out.println("The monthy interest percentage is: "+monthlyInterestPercentage);
	System.out.println("The period(in years) is: "+years);
	double numberOfPayments = years*monthsOfYear;
	double base = (1 + monthlyInterest);
	double a = Math.pow(base,numberOfPayments);
	double mortgage = principalAmount * ((monthlyInterest*(a))/((a)-1));
	System.out.println("The mortgage amount is: "+NumberFormat.getCurrencyInstance().format(mortgage));
	scanner.close();
	}
	}
