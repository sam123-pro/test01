package com.incomeTax.basetest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.incomeTax.BrowserManager.BrowserManager;
import com.incomeTax.pageobjects.AuthenticationPage;
import com.incomeTax.pageobjects.Registrationpage;

public class BaseTest {
 private WebDriver driver;
 protected AuthenticationPage ap;
 protected Registrationpage rp;
 
 @BeforeMethod
 public void precondition() {
	 
	 
	 
	 BrowserManager manager = new BrowserManager();
	 driver = manager.launchBrowser("CHROME");
	 driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     driver.manage().deleteAllCookies();
	 driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account#account-creation");
     ap = new AuthenticationPage(driver) ;
     rp = new Registrationpage(driver);
 }
 
 
// @AfterMethod
// public void postcondition() {
//	 driver.quit();
//	
}
 
 
