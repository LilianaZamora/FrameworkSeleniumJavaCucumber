package com.cucumber.base;

import java.io.*;
import java.util.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class BaseTest {
	
	public static WebDriver driver;
	public static Properties prop; 
    public static WebDriverWait wait; // Espera global
    public static final int DEFAULT_TIMEOUT = 10;
	
	public BaseTest() {
		prop = new Properties();
		try(FileInputStream fis = new FileInputStream("src/test/java/com/cucumber/config/config.properties")){
				prop.load(fis);
		}catch (IOException e) {
			e.printStackTrace();
		}		
	}
	
	public static void initBrowser() {
		String modo = System.getProperty("execMode");
		String browser = prop.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome") && modo.equals("headless")) {
			
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless"); //Sin interfaz gráfica
			options.addArguments("--window-size=1366,768"); //Tamaño de la ventana del navegador (ancho x alto)
			options.addArguments("--start-maximized"); //Abrir el navegador en tamaño maximizado
			options.addArguments("--disable-gpu"); //Desactiva la aceleración por hardware (GPU)
			options.addArguments("--ignore_certificate-errors"); //gnora errores de certificados SSL
			options.addArguments("--no-sandbox"); //Desactiva el modo sandboxing de Chrome
			options.addArguments("--disable-de-shm-usage"); //Cuando tienes problemas de memoria compartida 
			options.addArguments("--enable-automation"); //Indica que Chrome está siendo automatizado
			options.addArguments("--disable-extension"); //Desactiva opciones de Chrome
			options.addArguments("--incognito"); //modo incógnito, no se guarda el historial ni cookies persistentes
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);			
		}
		if(browser.equalsIgnoreCase("chrome") && !modo.equals("headless")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver(options);	
		}
		
			driver.manage().window().maximize();
			
			 // Inicializa la espera global con 10 segundos por defecto
	        setWaitTimeout(DEFAULT_TIMEOUT);
		}
	
	 public static void setWaitTimeout(int seconds) {
	        System.out.println("Set wait timeout to " + seconds + " seconds");
	        wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
	 }
}
