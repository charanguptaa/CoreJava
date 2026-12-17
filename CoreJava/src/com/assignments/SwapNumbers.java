package com.assignments;

public class SwapNumbers {

	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		
		System.out.println("Previous a value "+a);
		System.out.println("Previous b value "+b);
 
//		a=a^b; //30
//		b=b^a; //10
//		a=a^b; //20
		
		a=a|b; //30
		b=b^a; //10
		a=a^b; // 20
		
		System.out.println("After a value "+a);
		System.out.println("After b value "+b);
		
	}

}
