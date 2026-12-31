package com.assignments;

import java.util.Scanner;

public class FactorialUsingRecursion {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		
		int f=fact(n);
		System.out.println("Factorial is "+f);

	}

	 static int fact(int n) {
		
		 if(n==0||n==1) {
			 return 1;
		 }
		 return n*fact(n-1);
		
	}

}
