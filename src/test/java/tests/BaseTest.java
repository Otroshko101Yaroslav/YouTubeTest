package tests;

import driver.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    @BeforeMethod
    public void setUp() {
        DriverManager.initializeDriver();
        DriverManager.maximizeWindow();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
