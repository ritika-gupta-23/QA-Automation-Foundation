package com.qa.qa_automation_basics;

import java.util.Scanner;

public class SecondLargest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter three numbers for comparison:");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		
		//largest number 
		if(num1>num2 && num1>num3) {
			System.out.println(num1+" is larger");
		}
		else if(num2>num1 && num2>num3) {
			System.out.println(num2+" is larger");
		}
		else {
			System.out.println(num3+" is large");
		}
		
		//Second largest number
		System.out.println("Enter the limit of numbers:");
		int limit=sc.nextInt();
		
		int []n=new int[limit];
		System.out.println("Enter "+limit+" numbers :");
		for(int i=0;i<limit;i++) {
			n[i]=sc.nextInt();
		}
		
		int large=n[0];
		int secondlarge=0;
		boolean found=false;
		
		for(int i=1;i<limit;i++) {
			if(n[i]>large) {
				secondlarge=large;
				large=n[i];
				found=true;
			}
			else if(n[i]<large && (!found || n[i]>secondlarge)) {
				secondlarge=n[i];
				found=true;
			}
		}
		if(found) {
			System.out.println("Second largest number is:"+secondlarge);
		}
		else {
			System.out.println("number not exist.");
		}
		
		sc.close();

	}

}
