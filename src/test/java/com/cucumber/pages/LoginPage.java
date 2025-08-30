package com.cucumber.pages;

import com.cucumber.base.BaseTest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.*;

public class LoginPage extends BaseTest{
	
	@FindBy(css = "input[name='username']")
	WebElement userName;

	@FindBy(css = "input[name='password']")
	WebElement password;
	
	@FindBy(css = "button[type='submit']")
	WebElement loginButton;
	
	@FindBy(xpath = "//h6[text()='Dashboard']")
	WebElement dashboardTitle;	
	
	public LoginPage() {
		PageFactory.initElements(driver, this);	
	}
	
	public void verifyUserOnHomePage() throws InterruptedException{
		try {
		    WebElement loginTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h5.orangehrm-login-title")));
		    String textLogin = loginTitle.getText();
		    System.out.println("Texto: " + textLogin);
		    String expectedTitle = "Login";
		    assertEquals("Login title does not match", expectedTitle, textLogin);
		   
		} catch (Exception e) {
			 System.out.println("Options not available");
		}
	}
	
	public void userEntersValidCredentials() throws InterruptedException{
		String user = prop.getProperty("userName");
		String password = prop.getProperty("password");
		doLogin(user, password);			
	}
	
	public void doLogin(String user, String pass) throws InterruptedException{		 
		  wait.until(ExpectedConditions.visibilityOf(userName));
		    userName.clear();
		    userName.sendKeys(user);
		  wait.until(ExpectedConditions.visibilityOf(password));
		    password.clear();
		    password.sendKeys(pass);		    
		  wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
	}	
	
	public void verifyDashboardIsDisplayed() throws InterruptedException {
		setWaitTimeout(30);
	    try {
	        // Esperar a que el elemento dashboardTitle sea visible
	        wait.until(ExpectedConditions.visibilityOf(dashboardTitle));	        
	        // Obtener el texto del elemento
	        String actualText = dashboardTitle.getText();
	        String expectedText = "Dashboard";	        
	        System.out.println("Dashboard text: " + actualText);	        
	        // Validar que el texto sea igual a "Dashboard"
	        assertEquals("User is not on the Dashboard page", expectedText, actualText);
	        
	    } catch (Exception e) {
	        System.out.println("Dashboard title not found or not visible");	       
	        fail("Dashboard page is not displayed as expected.");
	    }
	}
}
