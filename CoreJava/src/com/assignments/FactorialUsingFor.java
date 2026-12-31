package com.assignments;

import java.util.Scanner;

public class FactorialUsingFor {

	public static void main(String[] args) {
		
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		
		int fact=1;
		for(int i=n;i>=1;i--) {
			fact=fact*i;
		}
		
		System.out.println("Factorial is "+fact);

	}

}
