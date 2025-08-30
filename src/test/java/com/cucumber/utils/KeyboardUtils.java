package com.cucumber.utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardUtils {

	 /**
     * Baja con la flecha hacia abajo 'n' veces y presiona ENTER.
     * 
     * @param driver WebDriver actual
     * @param times  Número de veces que se presiona ARROW_DOWN
     */
    public static void selectOptionWithArrowKeys(WebDriver driver, int times) {
        Actions actions = new Actions(driver);
        
        for (int i = 0; i < times; i++) {
            actions.sendKeys(Keys.ARROW_DOWN).perform();
        }
        
        actions.sendKeys(Keys.ENTER).perform();
    }
}
