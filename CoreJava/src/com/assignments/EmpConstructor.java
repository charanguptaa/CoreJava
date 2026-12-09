package com.assignments;


public class EmpConstructor {

	
	String ename;
	double sal;
	static String orgName="Vcube";
	static int count=0;
	EmpConstructor(String ename,double sal){
		System.out.println("Two -arg constructor");
		this.ename=ename;
		this.sal=sal;
	}
	
	{
		System.out.println("Instance block");
	}
	
	public static void main(String[] args) {
		System.out.println("Main  method started");
		
		EmpConstructor e1=new EmpConstructor("Ravi",200000);
		e1.display();
		EmpConstructor e2=new EmpConstructor("Ramesh",300000);
		e2.display();
		EmpConstructor e3=new EmpConstructor("Suresh",400000);
		e3.display();
		
		System.out.println("Main method ended");
	}
	
	void display() {
		System.out.println("Employee "+ (++count) +" :"+ename);
		System.out.println("Org name :"+orgName);
		System.out.println("Salary:"+sal);
				
		
	}

}
