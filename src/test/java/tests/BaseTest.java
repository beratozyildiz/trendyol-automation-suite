package tests;

import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Driver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        Driver.getDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownAndAttachLogs(ITestResult result) {
        Driver.quitDriver();

        try {
            String logContent = Files.readString(Paths.get("logs/test-log.txt"));
            Allure.addAttachment("Test Logs", "text/plain", logContent, ".txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
