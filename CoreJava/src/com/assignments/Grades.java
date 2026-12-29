package com.assignments;

import java.util.Scanner;

public class Grades {

	public static void main(String[] args) {
		System.out.println("Main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks");
		int marks = sc.nextInt();

		String grade = switch (marks / 10) { // input should be 40 - 100

		case 10, 9 -> {
			System.out.println("Excellent");
			yield "Grade A";
		}
		case 8 -> {
			System.out.println("Good");
			yield "Grade B";
		}
		case 6, 7 -> {
			System.out.println("Average");
			yield "Grade C";
		}
		case 4, 5 -> {
			System.out.println("Below Average");
			yield "Grade D";
		}
		default -> "Failed";

		};

		System.out.println("Grade is " + grade);
	}

}
