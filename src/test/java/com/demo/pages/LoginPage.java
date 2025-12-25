package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	
	By email = By.id("Email");
	By password = By.id("Password");
	By loginButton = By.cssSelector("input.button-1.login-button");
	
	
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	
	public void openPage() {
		driver.get("http://demowebshop.tricentis.com/login");
	}
	
	public void enterEmail(String mail) {
		driver.findElement(email).sendKeys(mail);
	}
	
	public void enterPassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	public void login(String mail, String pwd) {
		enterEmail(mail);
		enterPassword(pwd);
		clickLogin();
	}

}
