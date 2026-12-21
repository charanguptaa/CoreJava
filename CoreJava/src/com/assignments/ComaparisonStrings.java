package com.assignments;

public class ComaparisonStrings {

	public static void main(String[] args) {
		
		String s1="Java123";
//		String s2="Java123";
		String s3=new String("Java123"); // false when then string variable and String object  is compared
//		because the address of the object and variable are different, it compares the addressess
//		when the variable are compared it checks the content
		System.out.println(s1==s3);//false
		System.out.println(s1.equals(s3));//true

	}	

}
