package com.qa.qa_automation_basics;

public class FrameworkRunner {

	public static void main(String[] args) {
		LoginPage login = new LoginPage("chrome");
		login.openurl("https:google.com");
		System.out.println("Invalid login");
		login.login("", "");
		System.out.println("valid login");
		login.login("jhon", "demo");
		System.out.println("Testing runtime polymorphism");
		BasePage page = new LoginPage("Edge");
		page.openurl("https:parasoft.com");

	}

}
