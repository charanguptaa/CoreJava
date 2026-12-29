package com.assignments;

import java.util.Scanner;

public class SumOfNaturalNumbers {

	static int sum(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		return sum;
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Value");
		int n = sc.nextInt();

		int total = sum(n);

		System.out.println("Sum is : " + total);

	}

}
