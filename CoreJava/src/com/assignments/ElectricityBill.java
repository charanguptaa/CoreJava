package com.assignments;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the units");
		double bill=sc.nextInt();
		

		if(bill>0 &&bill<=50) {
			bill*=0.5;
		}
		else if(51<=bill && bill<=150) {
			bill*=0.75;
			
		}
		else if(151>=bill && bill<=250) {
			bill*=0.2;
		}
		else if(bill>250) {
			bill*=1.50;
		}
		else {
			System.out.println("Entered the incorrect units ");
		}
		System.out.println("Your electricity bill is "+bill);
		
		}
		

}
