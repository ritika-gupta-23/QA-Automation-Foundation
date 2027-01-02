package com.qa.qa_automation_basics;

public class BasePage {

	protected String broname;

	public BasePage(String broname) {
		this.broname = broname;
		System.out.println("using construtor.");
	}

	public void openurl(String url) {
		System.out.println("Opening " + url + "in" + broname);
	}

	public void clickelement(String element) {
		System.out.println("Clicking on element:" + element);
	}

	public void clickelement(String element, int num) {
		System.out.println("waiting:" + num + "s and clicking on:" + element);
	}

	public static void main(String[] args) {
		BasePage bp = new BasePage("chrome");
		bp.openurl("www.google.com");
		bp.clickelement("Log in Button");
		bp.clickelement("submit button", 5);
	}

}
