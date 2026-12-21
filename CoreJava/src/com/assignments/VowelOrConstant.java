package com.assignments;

import java.util.Scanner;

public class VowelOrConstant {

	public static void main(String[] args) {
		
		System.out.println("Main method started");
		Scanner sc=new Scanner (System.in);
		char ch=sc.next().charAt(0);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			System.out.println("charcter is  vowel");
		}
		else {
			System.out.println("character is constant");
		}


	}

}
