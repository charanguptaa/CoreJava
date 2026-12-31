package com.assignments;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum += i;
				System.out.print(i + " ");
			}
		}
		System.out.print("are divisors");
		String Pn = (sum == n) ? "Perfect Number" : "Not a Perfect Number";
		System.out.println("\n" + n + " is " + Pn);

	}

}
