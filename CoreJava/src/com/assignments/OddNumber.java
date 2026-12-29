package com.assignments;

import java.util.Scanner;

public class OddNumber {

	static void odd(int n) {

		for (int i = 0; i <= n; i++) {
			if (i % 2 == 1 && i != 0) {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		odd(n);

	}

}
