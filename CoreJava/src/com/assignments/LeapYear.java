package com.assignments;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a year");
		int year=sc.nextInt();
//		if(year%4 ==0) {
//			if(year %100 ==0) {
//				if(year %4==0) {
//					System.out.println("it is a leap year");
//				}
//				
//			}
//			else {
//				System.out.println("Not a leap year");
//			}
//		}
		
		
		if((year%4==0 && (year%100)!=0 )|| year %400==0) {
			System.out.println("It is leap year");
			
		}
		else {	
			System.out.println("It is not a leap year");
		}
	}

}
