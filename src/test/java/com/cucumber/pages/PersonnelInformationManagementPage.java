package com.cucumber.pages;

import com.cucumber.base.BaseTest;

import static org.junit.Assert.assertEquals;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.*;
import com.cucumber.utils.ExcelUtils;
import static org.junit.Assert.assertTrue;
import com.cucumber.utils.KeyboardUtils;

public class PersonnelInformationManagementPage extends BaseTest{	

	@FindBy(xpath = "//span[text()='PIM']")
	WebElement pimLink;  
	
	@FindBy(linkText = "Add Employee")
    WebElement addEmployee; 
	
	@FindBy(xpath = "//button[contains(@class, 'oxd-button') and contains(@class, 'orangehrm-left-space') and normalize-space(.)='Save']")
	WebElement btnSave;
	
	@FindBy(xpath = "//h6[text()='Personal Details']")
	WebElement personalDetailsHeader;
	
	@FindBy(xpath = "//div[@class='oxd-select-text oxd-select-text--active'][1]")
	WebElement nationality;
	
	@FindBy(xpath = "//div[@class='oxd-select-text oxd-select-text--active'][1]")
	WebElement maritalStatus;
	
	@FindBy(xpath = "//label[.//span[contains(@class, 'oxd-radio-input')] and contains(., 'Male')]")
	WebElement genderMale;

	@FindBy(xpath = "//label[.//span[contains(@class, 'oxd-radio-input')] and contains(., 'Female')]")
	WebElement genderFemale;
	
	@FindBy(xpath = "(//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space'])[1]")
	WebElement btnSavePersonalDetailsButton;
	
	public PersonnelInformationManagementPage() {
		PageFactory.initElements(driver, this);	
	}
	
	public void clickPIMLink() {
	    try {
	        System.out.println("Buscando el enlace PIM directamente con By...");	 
	        wait.until(ExpectedConditions.elementToBeClickable(pimLink)).click();
	        System.out.println("Successfully clicked on the PIM link");
	    } catch (Exception e) {
	        System.err.println("Error al hacer click en el enlace PIM: " + e.getMessage());
	        throw e;
	    }
	}
	
	public void clickAddEmployeeLink() {
	    try {
	        System.out.println("Esperando que el enlace Add Employee sea visible...");
	        wait.until(ExpectedConditions.visibilityOf(addEmployee));
	        System.out.println("Add Employee visible. Intentando hacer clic...");
	        wait.until(ExpectedConditions.elementToBeClickable(addEmployee)).click();
	        System.out.println("Successfully clicked on the Add Employee link");
	    } catch (Exception e) {
	        System.err.println("Add Employee link not clickable: " + e.getMessage());
	        throw e;
	    }
	}
	
	public void verifyEmployeeDetailsPageIsDisplayed() {
	    wait.until(ExpectedConditions.visibilityOf(personalDetailsHeader));
	    assertTrue("You're not on the employee details page", personalDetailsHeader.isDisplayed());
	}
	
	public void entersTheEmployeesPersonalInformation() {
		Map<String, String> data = ExcelUtils.loadAvailableRecordAndMarkUsed("src/test/resources/datos.xlsx");		
		String firstName = data.get("Primer Nombre");
		String middleName = data.get("Segundo Nombre");
		String lastName = data.get("Apellido");
		String otherId = data.get("Cedula");
		String driversLicenseNumber = data.get("Licencia de Conduccion");
		String licenseExpiryDate = data.get("Fecha Expiracion Licencia");
		String dateOfBirth = data.get("Fecha de Nacimiento");
		
		try {
			WebElement nameFieldFirstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
			nameFieldFirstName.sendKeys(firstName);
			
			// Solo llenar el campo si hay valor
			if (middleName != null 
		            && !middleName.trim().isEmpty() 
		            && !middleName.trim().equalsIgnoreCase("null")) {
		            WebElement nameFieldMiddleName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName")));
		            nameFieldMiddleName.sendKeys(middleName);
		        } else {
		            System.out.println("Middle Name is empty or 'null'. Skipping field.");
		        }			
			
			WebElement nameFieldLastName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName")));
			nameFieldLastName.sendKeys(lastName);			
			
			wait.until(ExpectedConditions.elementToBeClickable(btnSave)).click();
			
			// Other Id (optional)
			if (otherId != null 
		            && !otherId.trim().isEmpty() 
		            && !otherId.trim().equalsIgnoreCase("null")) {
			    WebElement nameFieldOtherId = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Other Id']/following::input[1]")));
			    nameFieldOtherId.sendKeys(otherId);
			} else {
			    System.out.println("Other Id is empty or 'null'. Skipping field.");
			}

			// Driver's License Number (optional)
			if (driversLicenseNumber != null 
		            && !driversLicenseNumber.trim().isEmpty() 
		            && !driversLicenseNumber.trim().equalsIgnoreCase("null")) {
			    WebElement nameFieldDriversLicenseNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()=\"Driver's License Number\"]/following::input[1]")));
			    nameFieldDriversLicenseNumber.sendKeys(driversLicenseNumber);
			} else {
			    System.out.println("Driver's License Number is empty or 'null'. Skipping field.");
			}

			// License Expiry Date (optional)
			if (licenseExpiryDate != null 
		            && !licenseExpiryDate.trim().isEmpty() 
		            && !licenseExpiryDate.trim().equalsIgnoreCase("null")) {
			    WebElement nameFieldLicenseExpiryDate = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='License Expiry Date']/following::input[1]")));
			    nameFieldLicenseExpiryDate.sendKeys(licenseExpiryDate);
			} else {
			    System.out.println("License Expiry Date is empty or 'null'. Skipping field.");
			}	
			
			//Nationality
			String nationalityIndex = data.get("Id Nacionalidad"); // Ej: "10" en Excel
			if (nationalityIndex != null && !nationalityIndex.trim().isEmpty() && !nationalityIndex.equalsIgnoreCase("null")) {
			    try {
			        int index = Integer.parseInt(nationalityIndex.trim());

			        // Abrir el dropdown
			        wait.until(ExpectedConditions.elementToBeClickable(nationality)).click();
			        
			        // Usar teclado para navegar a la opción correspondiente
			        KeyboardUtils.selectOptionWithArrowKeys(driver, index);

			        System.out.println("Selected nationality option by index: " + index);
			    } catch (NumberFormatException e) {
			        System.err.println("Invalid nationality index in Excel: " + nationalityIndex);
			    } catch (Exception e) {
			        System.err.println("Error selecting nationality by index: " + e.getMessage());
			    }
			} else {
			    System.out.println("Nationality index is empty or 'null'. Skipping selection.");
			}	
	     			
			// Marital Status
			String maritalStatusIndexStr = data.get("Id Estado Civil");
			if (maritalStatusIndexStr != null && !maritalStatusIndexStr.trim().isEmpty() && !maritalStatusIndexStr.equalsIgnoreCase("null")) {
			    try {
			        int maritalStatusIndex = Integer.parseInt(maritalStatusIndexStr.trim());
			        wait.until(ExpectedConditions.elementToBeClickable(maritalStatus)).click();
			        KeyboardUtils.selectOptionWithArrowKeys(driver, maritalStatusIndex);
			        System.out.println("Marital Status selected: index " + maritalStatusIndex);
			    } catch (NumberFormatException e) {
			        System.out.println("Invalid marital status index in Excel: " + maritalStatusIndexStr);
			    }
			} else {
			    System.out.println("Marital Status index is missing or null. Skipping selection.");
			}
				        
	        // Date of Birth (optional)
	        if (dateOfBirth != null 
		            && !dateOfBirth.trim().isEmpty() 
		            && !dateOfBirth.trim().equalsIgnoreCase("null")) {
			    WebElement nameFieldDateOfBirth = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Date of Birth']/following::input[1]")));
			    nameFieldDateOfBirth.sendKeys(dateOfBirth);
			} else {
			    System.out.println("Date of Birth is empty or 'null'. Skipping field.");
			}	   
	        
	     // Obtener el género desde Excel
	        String gender = data.get("Genero");

	        if (gender != null && !gender.trim().isEmpty() && !gender.trim().equalsIgnoreCase("null")) {
	            gender = gender.trim().toLowerCase();

	            // Validar ignorando mayúsculas y espacios
	            if (gender.equalsIgnoreCase("masculino") || gender.equalsIgnoreCase("male")) {
	                wait.until(ExpectedConditions.elementToBeClickable(genderMale)).click();
	                System.out.println("Selected gender: Male");
	            } else if (gender.equalsIgnoreCase("femenino") || gender.equalsIgnoreCase("female")) {
	                wait.until(ExpectedConditions.elementToBeClickable(genderFemale)).click();
	                System.out.println("Selected gender: Female");
	            } else {
	                System.out.println("Unrecognized gender value in Excel: '" + gender + "'");
	            }
	        } else {
	            System.out.println("Gender is empty or 'null'. Skipping gender selection.");
	        }
		     			
		}catch (Exception e) {
			System.out.println("Data entry error: " + e.getMessage());
		}
			
	}
	
	public void savesTheFormData() throws InterruptedException{
		try {
			  wait.until(ExpectedConditions.elementToBeClickable(btnSavePersonalDetailsButton)).click();
			  Thread.sleep(5000);
			  ExcelUtils.setFirstAvailableAsUsed("src/test/resources/datos.xlsx");
			
		}catch (Exception e) {
			System.out.println("Option not available");
		}
	}
}
