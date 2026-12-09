package com.fundamentals;

public class Bike {
	
	String brand;
	String model;
	String color;
	double price;
	int year;
	
	
	Bike(){
		System.out.println(" No arg constructor");
	}
	Bike(String brand){
		this.brand=brand;
		System.out.println(" one arg constructor");
	}
	
	Bike(String brand,String model,String color,double price,int year){
		System.out.println("One arg Constructor");
		this.brand=brand;
		this.model=model;
		this.color=color;
		this.price=price;
		this.year=year;
		
		
	}
	

	public static void main(String[] args) {
		Bike b=new Bike();
		b.info();
		Bike b1=new Bike("Yamaha");
		b1.info();
		
	}
	void info() {
		System.out.println("Brand of bike : "+brand);
		System.out.println("model of bike : "+model);
		System.out.println("color of bike : "+color);
		System.out.println("price of bike : "+price);
		System.out.println("year of bike : "+year);

	}

}
