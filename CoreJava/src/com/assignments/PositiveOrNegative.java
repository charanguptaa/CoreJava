package com.assignments;

import java.util.Scanner;

public class PositiveOrNegative {

	public static void main(String[] args) {
		System.out.println("Main method started ");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=sc.nextInt();
		
		
		if(a>=0)
			System.out.println("it is positive number");
		
		else
			System.out.println("it is negative number");
		
//		System.out.println("Main method ended ");


	}

}
