package com.fundamentals;

public class TestDemo1 {

	int add(int a,int b) {
	  
		System.out.println("Addition :"+(a+b));
//		sub((a+b),b);
		return a+b;
	}
	
	
    int sub(int a,int b) {
		System.out.println("sub :"+(a-b));
		return a-b;
		
	}

    int mul(int a,int b) {
		System.out.println("mul :"+(a*b));
		return a*b;
	
}

    int  div(int a,int b) {
		System.out.println("div :"+(a/b));
		return a/b;
	
}
	
	
	
	public static void main(String[] args) {
		TestDemo1 t=new TestDemo1();
		
		int c=t.add(9, 10);
		int d=t.sub(c, 10);
		int e=t.mul(d,10);
		int f=t.div(e,10 );
		
		
		
		

	}

}
