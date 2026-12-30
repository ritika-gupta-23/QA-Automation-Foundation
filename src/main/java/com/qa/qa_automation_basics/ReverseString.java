package com.qa.qa_automation_basics;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//method 1 using StringBuilder
		System.out.println("Enter a word which you want to reverse:");
		String word=sc.nextLine();
		System.out.println("Word is="+word);
		if(word==null||word.trim().isEmpty()) {
			System.out.println("please enter valid text.");
		}
		String[] str=word.trim().split("  ");	
		for(int i=0;i<str.length;i++) {
			str[i]=new StringBuilder(str[i]).reverse().toString();
			}
		System.out.println(String.join("  ", str));
		
		
		//method 2
		System.out.println("Enter a word which you want to reverse:");
		String word1=sc.nextLine();
		System.out.println("Word is="+word1);
		if(word1==null||word1.trim().isEmpty()) {
			System.out.println("please enter valid text.");
		}
		String[] str1=word1.split("  ");
		String result=" ";		
		
		for(int i=0;i<str1.length;i++) {
			String s=str1[i];
			String rev="";
			for(int j=s.length()-1;j>=0;j--) {
				rev=rev+s.charAt(j);
			}
			result=result+rev+" ";
		}
		System.out.println("reverse is="+result);
	
		sc.close();
	}

}
