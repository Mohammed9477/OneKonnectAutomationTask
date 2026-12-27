package utilities.extentReport;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.driverManger.DriverManger;

import java.io.ByteArrayInputStream;

public class ExtentReportListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            WebDriver driver = DriverManger.getDriver();
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Failure Screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
            }
            Allure.addAttachment("Failed URL", "text/plain", driver.getCurrentUrl());
        } catch (Exception ignored) {
            // Avoid masking the original test failure
        }
    }
}
