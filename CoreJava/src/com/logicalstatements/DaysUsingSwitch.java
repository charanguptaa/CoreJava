package com.logicalstatements;

import java.util.Scanner;

public class DaysUsingSwitch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String a="";
		
		do {
			System.out.println("Entered a Day");
			String day=sc.next().toLowerCase();
			switch(day) {
			case "mon"->System.out.println("It is a Lazy Day");
			case "tue","wed","thu"->System.out.println("Rotuine day");
			case "fri"->System.out.println("Weekend mode started");
			case "sat","sun"->System.out.println("Fun day and Holiday");
			default ->System.out.println("please re-enter valid day"); 

	}
		
		System.out.println("Do you want to continue please enter Y for yes and N for No");
		a=sc.next();

	}while(a.equalsIgnoreCase("y"));

}
}
