package tax;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Weekly income: ");
		double income = scanner.nextDouble();
		double taxRate;
		
		if (income < 500) {
			taxRate = 0.10;
		} else if (income < 1500) {
			taxRate = 0.15;
		} else if (income < 2500) {
			taxRate = 0.20;
		} else {
			taxRate = 0.30;
		}
		
		double taxWithholding = income * taxRate;
		
		System.out.printf("Weekly Income: $%.2f%n", income);
		System.out.printf("Tax Rate: %.0f%%%n", taxRate * 100);
		System.out.printf("Withholding Amount: $%.2f%n", taxWithholding);
		
		scanner.close();

	}

}
