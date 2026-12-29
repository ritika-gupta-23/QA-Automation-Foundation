package com.qa.qa_automation_basics;

import java.util.HashMap;
import java.util.Scanner;

public class characterfrequency2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a word to check count of every character:");
		String word=sc.nextLine();
		if(word==null||word.trim().isEmpty()) {
			System.out.println("please enter valid text.");
		}
		else {
		HashMap<Character,Integer> map=new HashMap<>();
		for (int i=0;i<word.length();i++) {
			char ch=word.charAt(i);
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
		}
		System.out.println("character Frequency:");
		for(HashMap.Entry<Character,Integer> entry:map.entrySet()) {
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
		sc.close();

	}

}}
