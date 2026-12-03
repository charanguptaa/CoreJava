package com.javaintro;

import java.util.Scanner;

public class TestDemo7 {

	void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter all inter second year six marks :");
		int Maths2A = sc.nextInt();
		int Maths2B = sc.nextInt();
		int Physics = sc.nextInt();
		int Chemistry = sc.nextInt();
		int Sanskrit = sc.nextInt();
		int English = sc.nextInt();
		
		System.out.println("Enter all Btech sgpa :");

		double res1=sc.nextDouble();
		double res2=sc.nextDouble();
		double res3=sc.nextDouble();
		double res4=sc.nextDouble();
		double res5=sc.nextDouble();
		double res6=sc.nextDouble();
		double res7=sc.nextDouble();
		double res8=sc.nextDouble();

		
		

		interMath2AMarks(Maths2A);
		interMath2BMarks(Maths2B);
		interPhyMarks(Physics);
		interChemMarks(Chemistry);
		interSanAMarks(Sanskrit);
		interEngMarks(English);
		total_marks(Maths2A,Maths2B,Physics,Chemistry,Sanskrit,English);
		
		
		FirstSemRes(res1);
		SecondSemRes(res2);
		ThirdSemRes(res3);
		FourthSemRes(res4);
		FifthSemRes(res5);
		SixthSemRes(res6);
		sevenSemRes(res7);
		EightSemRes(res8);
		
		cgpa(res1,res2,res3,res4,res5,res6,res7,res8);
		

		sc.close();
		System.out.println("main method ended");

	}

	void interMath2AMarks(int a) {
		System.out.println("Maths 2A Marks :" + a);

	}
	void interMath2BMarks(int a) {
		System.out.println("Maths 2B Marks :" + a);

	}
	void interPhyMarks(int a) {
		System.out.println("Physics Marks :" + a);

	}
	void interChemMarks(int a) {
		System.out.println("Chemistry Marks :" + a);

	}
	void interSanAMarks(int a) {
		System.out.println("Sanskrit Marks :" + a);

	}
	void interEngMarks(int a) {
		System.out.println("Eng Marks :" + a);

	}
	
	void total_marks(int a,int b,int c,int d, int e,int f) {
		int total_marks=(a+b+c+d+e+f);
		System.out.println("Total Inter Second Year Marks :"+total_marks);
	}
	
	
//	Btech Result
	
	void FirstSemRes(double d) {
		System.out.println("FirstSemRes :"+d);
	}
	
	void SecondSemRes(double d) {
		System.out.println("SecondSemRes : "+d);
	}
	
	void ThirdSemRes(double d) {
		System.out.println("ThirdSemRes : "+d);
	}
	
	void FourthSemRes(double d) {
		System.out.println("FourthSemRes : "+d);
	}
	
	void FifthSemRes(double d) {
		System.out.println("FifthSemRes : "+d);
	}
	
	void SixthSemRes(double d) {
		System.out.println("SixthSemRes : "+d);
	}
	
	void sevenSemRes(double d) {
		System.out.println("sevenSemRes : "+d);
	}
	
	void EightSemRes(double d) {
		System.out.println("EightSemRes : "+d);
	}
	
//	8.92 9.08 8.47 8.37 7.95 8.42 7.57 10
	void cgpa(double a,double b,double c,double d,double e,double f,double g,double i) {
		double total_cgpa=a+b+c+d+e+f+g+i;
		System.out.println("Total CGPA :"+total_cgpa/8);
	}
	
	
	

}
