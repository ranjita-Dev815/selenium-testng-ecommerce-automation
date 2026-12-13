package com.qa.base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        if (BaseTest.driver() == null) return;
        File shot = ((TakesScreenshot) BaseTest.driver()).getScreenshotAs(OutputType.FILE);
        try {
            Path dir = Files.createDirectories(Path.of("target", "screenshots"));
            String name = result.getMethod().getMethodName() + "-" + System.currentTimeMillis() + ".png";
            Files.copy(shot.toPath(), dir.resolve(name));
        } catch (IOException e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }
}
