package com.assignments;

import java.util.Scanner;

public class Day {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String a="";
		
		do {
			System.out.println("Entered a Day");
			int num=sc.nextInt();
			switch(num) {
			case 1->System.out.println("Monday");
			case 2->System.out.println("Tuesday");
			case 3->System.out.println("wednesday");
			case 4->System.out.println("Thursday");
			case 5->System.out.println("Friday");
			case 6->System.out.println("saturday");
			case 7->System.out.println("sunday");

			default ->System.out.println("Invalid Number"); 

	}
		
		System.out.println("Do you want to continue please enter Y for yes and N for No");
		a=sc.next();

	}while(a.equalsIgnoreCase("y"));

}
}
