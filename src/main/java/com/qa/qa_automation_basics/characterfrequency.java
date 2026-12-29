package com.qa.qa_automation_basics;

public class characterfrequency {
	
	public static void main(String[] args) {
		String word="Banana";
		for(int i=0;i<word.length();i++) {
			boolean counted=false;
		
		for (int k=0;k<i;k++) {
			if (word.charAt(i)==word.charAt(k)) {
				counted=true;
				break;
			}
		}
			if(!counted) {
				int count=0;
				for(int j=0;j<word.length();j++) {
					if(word.charAt(i)==word.charAt(j)) {
						count++;
					}
				}
				
			
		
			System.out.println(word.charAt(i)+" = "+count);
		}
		//System.out.println(count);

	}
}
	}

