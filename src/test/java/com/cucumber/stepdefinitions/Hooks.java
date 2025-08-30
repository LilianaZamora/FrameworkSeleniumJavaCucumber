package com.cucumber.stepdefinitions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.cucumber.base.BaseTest;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks extends BaseTest {

    @AfterStep
    public void takeScreenshotAfterStep(Scenario scenario) {
        try {
            Thread.sleep(500); // wait half a second before taking screenshot

            // Check that driver is not null
            if (driver == null) {
                System.out.println("Driver is not initialized in Hooks");
                return;
            }

            // Take screenshot as bytes to attach to report
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "screenshot");

            // Take screenshot as file to save on disk
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Create path to save screenshot
            Path destPath = Paths.get("target", "screenshots",
                scenario.getName().replaceAll(" ", "_") + "_" + System.currentTimeMillis() + ".png");

            // Create directories if they do not exist
            Files.createDirectories(destPath.getParent());

            // Copy screenshot file to destination
            Files.copy(srcFile.toPath(), destPath);

            System.out.println("Screenshot saved at: " + destPath.toAbsolutePath());

        } catch (IOException e) {
            System.err.println("Error saving screenshot: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error in screenshot hook: " + e.getMessage());
            e.printStackTrace();
        }
    }
}