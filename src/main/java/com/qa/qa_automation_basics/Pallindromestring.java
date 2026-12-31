package com.qa.qa_automation_basics;

import java.util.Scanner;

public class Pallindromestring {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a word:");
		 String word=sc.nextLine();
		 
		 //method using for loop
		// String rev="";
//		 for(int i=word.length()-1;i>=0;i--) {
//			 rev=rev+word.charAt(i);
//		 }
		 
		 //method using stringbuilder
		 String rev=new StringBuilder(word).reverse().toString();
			
			 
				if(word.equals(rev)) {
					System.out.println("word is pallindrome");
				}
				else {
					System.out.println("not pallindrome");
				}
			 
			 
			sc.close(); 
	}
		 

	}


