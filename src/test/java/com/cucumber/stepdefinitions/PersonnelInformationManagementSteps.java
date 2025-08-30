package com.cucumber.stepdefinitions;

import com.cucumber.base.BaseTest;
import com.cucumber.pages.PersonnelInformationManagementPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;


public class PersonnelInformationManagementSteps extends BaseTest{
	
	PersonnelInformationManagementPage pimPage = new PersonnelInformationManagementPage();				
	
	@And("^the user clicks on the PIM link$")
	public void TheUserClickOnThePIMlink() throws InterruptedException {		
		pimPage.clickPIMLink();
	}
	
	@And("^the user clicks on the Add Employee link$")
	public void TheUserClickOnTheAddEmployeelink() throws InterruptedException {	
	    pimPage.clickAddEmployeeLink();
	}
	
	@And("^the user enters the employees personal information$")
	public void TheUserEntersTheEmployeesPersonalInformation() throws InterruptedException {	
	    pimPage.entersTheEmployeesPersonalInformation();
	}	
	
	@And("the employee details page is displayed")
    public void TheEmployeeeDetailsPageIsDisplayed() throws InterruptedException{
        pimPage.verifyEmployeeDetailsPageIsDisplayed();
    }
	
	@And("the user saves the form data")
    public void TheUserSavesTheFormData() throws InterruptedException{
        pimPage.savesTheFormData();
    }
}
