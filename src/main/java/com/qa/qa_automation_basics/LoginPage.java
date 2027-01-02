package com.qa.qa_automation_basics;

public class LoginPage extends BasePage {
	private String user = "#username";
	private String password = "#Password";

	public LoginPage(String broname) {
		super(broname);
	}

	// constructor
	public void login(String user, String password) {
		if (user == null || user.trim().isEmpty() || password == null || password.trim().isEmpty()) {
			System.out.println("Username and password cannot be empty.");
			return;
		}
		System.out.println("Entering username:" + user);
		System.out.println("Entering Password:" + password);
		clickelement("Login Button", 2);
	}

	@Override
	public void openurl(String url) {
		System.out.println("Navigating to secure login page" + url + "on" + broname);
	}

	public static void main(String[] args) {
		LoginPage page = new LoginPage("Chrome");
		page.openurl("www.google.com/Login");
		page.login("ritika", "1234");

	}

}
