package com.assignments;

public class Car {
	
	String brand;
	String model;
	String color;
	int year;
	
	
	public Car(String brand, String model, String color, int year) {
		System.out.println("four arg constructor");
		this.brand = brand;
		this.model = model;
		this.color = color;
		this.year = year;
	
	}

	public Car(String brand, String model, String color) {
		System.out.println("three arg constructor");
		this(brand,model,color,2026);	

	}

	Car(String brand,String model){
		System.out.println("two arg constructor");
		this(brand,model,"red");
		

		
	}
	
	Car(String brand){
		System.out.println("one arg constructor");
		this(brand,"thar");
		
	}
	
	Car(){
		System.out.println("No arg constructor");
	}


	public static void main(String[] args) {
		System.out.println("Main method started");
		
		Car c=new Car();
		c.carInfo();
		
		Car c1=new Car("Mahindra");
		c1.carInfo();
		
		Car c2=new Car("tata","sierra");
		c2.carInfo();
		
	}
	
	
	void carInfo() {
		System.out.println("Brand of the car :"+brand);
		System.out.println("Model of the car :"+model);
		System.out.println("color of the car :"+color);
		System.out.println("Year of the car :"+year);	
		System.out.println("***************");
		
	}

}
