package com.qa.qa_automation_basics;

//import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicates {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//method 1 using HashSet
		System.out.println("Enter a string which duplicates you want to remove:");
		String str=sc.nextLine();
		
		LinkedHashSet<Character> set=new LinkedHashSet<>();
		StringBuilder result=new StringBuilder();
		if(str==null||str.trim().isEmpty()) {
			System.out.println("please enter valid text.");
		}
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(set.add(ch)) {
				result.append(ch);
			}
		}
		System.out.println("After removing duplicates:"+result.toString());
		
		
		//method 2 using stringBuilder
		System.out.println("Enter a string:");
		String str1=sc.nextLine();
		StringBuilder result1=new StringBuilder();
		if(str1==null||str1.trim().isEmpty()) {
			System.out.println("please enter valid text.");
		}
		for(int i=0;i<str1.length();i++) {
			char ch1=str1.charAt(i);
			if(result1.indexOf(String.valueOf(ch1))==-1) {
				result1.append(ch1);
			}
		}
		System.out.println("After removing duplicates:"+result1);
		
		
		sc.close();
	}

}
