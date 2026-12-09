package com.fundamentals;

public class Student {
    
	int id;
	String name;
	
	
	//No-arg constructor
	Student(){
		System.out.println("No arg constructor");
		
	}
	
	Student(int id,String name){
		this.id=id;
		this.name=name;
	}
	
	 public static void main(String[] args) {
		System.out.println("Main method started");
		
//		Student s=new Student();
//		s.id=101;
//		s.name="Ravi";
//		System.out.println("Id : "+s.id);
//		System.out.println("name : "+s.name);
		
		Student s2=new Student(102,"Suresh");
		s2.StudentInfo(104,"kasi"); //Here s2 object data is override
		
		System.out.println("Main method ended");
		
		
    
	}
	 
	 void StudentInfo(int id,String name) { 
		 System.out.println("Id : "+id);
		 System.out.println("Name : "+name);
	 }

}
