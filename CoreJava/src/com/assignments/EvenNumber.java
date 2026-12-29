package com.assignments;

import java.util.Scanner;

public class EvenNumber {

	static void even(int n) {

		for (int i = 0; i <= n; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println(i);
			}
		}

	}

	void main(String[] args) {

		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		even(n);

	}

}
