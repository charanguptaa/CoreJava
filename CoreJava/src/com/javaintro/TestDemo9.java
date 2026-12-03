package com.javaintro;

public class TestDemo9 {
	//Auto Boxing
	//Converting primitive data type into wrapper classes
	int a=100;
	Integer b=a;
	
	//Auto Unboxing
	//Converting wrapper object data type to primitive object
	Character c='k';
	char d=c;
	
	class Student {
		int flat;
		String street;
		String city;
		String state;
		Address address;
		
	}
	class Address{
		int pincode;
	}

	public static void main(String[] args) {
		
		TestDemo9 t=new TestDemo9();
        System.out.println(t.b);
        System.out.println(t.d);
        TestDemo9.Student s=t.new Student(); 
        s.flat=403;
        
        System.out.println(s.flat);
        
		
	}

}
