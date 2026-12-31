package com.assignments;

import java.util.Scanner;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int sum = 0;
		for (int i = 2; i <= n * 2; i = i + 2) {
			sum += i;

		}
		System.out.println("Sum of " + n + " even numbers  is " + sum);

	}

}
