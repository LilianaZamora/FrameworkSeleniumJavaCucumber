package com.cucumber.stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cucumber.base.BaseTest;
import com.cucumber.pages.LoginPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageSteps extends BaseTest{
	
	@Before
	public void openBrowser() {
		BaseTest.initBrowser();		
	}
	
	@After
	public void tearDown() throws InterruptedException{
		 Thread.sleep(5000);  // Espera 5 segundos para que puedas ver el navegador abierto
		 if (driver != null) {
		        driver.quit();
		  }
	}
	
	LoginPage loginPage;
	
	@Given("^the user is on the home page$")
	public void TheUserIsOnTheHomePage() {
		String url = prop.getProperty("applicationUrl");
		driver.get(url);
		
		  // Usar espera global para esperar que campo username esté visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        
	loginPage = new LoginPage();
	}
	
	@When("^the user verifies that the login page is displayed$")
	public void TheUserVerifiesThatTheLoginPageIsDisplayed() throws InterruptedException {		
		loginPage.verifyUserOnHomePage();
	}
	
	@And("^the user enters valid credentials$")
	public void TheUserEntersValidCredentials() throws InterruptedException {		
		loginPage.userEntersValidCredentials();
	}	 
	
	@Then("^the user should be redirected to the dashboard$")
	public void TheUserShouldBeRedirectedToTheDashboard() throws InterruptedException {		
		 loginPage.verifyDashboardIsDisplayed(); 
	}	
}
