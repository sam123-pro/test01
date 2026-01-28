package com.incomeTax.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class Registrationpage  {
	
	
	private WebDriver driver;
	
final private By mailid = By.xpath("//input[@name='email_create']");
final private By createacc = By.xpath("//button[@id='SubmitCreate']");
final private By maleCB = By.xpath("//input[@id='id_gender1']");
final private By firstnameTF = By.xpath("//input[@id='customer_firstname']");
final private By lastnameTF = By.xpath("//input[@id='customer_lastname']");
final private By pwdTF = By.xpath("//input[@id='passwd']");
final private By bdate = By.xpath("//select[@id='days']");
final private By bmonth = By.xpath("//select[@id='months']");
final private By byear = By.xpath("//select[@id='years']");
final private By registerbtn = By.xpath("//span[.='Register']");



public Registrationpage(WebDriver driver){
	this.driver = driver;
}

public void enteremail(String emailid ) {
	driver.findElement(mailid).sendKeys(emailid);
	
}

public void clickCreate() {
	driver.findElement(createacc).click();
}

public void clickCB() {
	driver.findElement(maleCB).click();
}
	
public void enterFN(String fnvalue) {
	driver.findElement(firstnameTF).sendKeys(fnvalue);
}

public void enterLN(String lnvalue) {
	driver.findElement(lastnameTF).sendKeys(lnvalue);
}

public void enterpwd(String pwdvalue) {
	driver.findElement(pwdTF).sendKeys(pwdvalue);
}

public void selectDOB(String date,String month,String year) {
	Select d = new Select(driver.findElement(bdate));
	d.selectByValue(date);
	
	Select m = new Select(driver.findElement(bmonth));
	m.selectByValue(month);
	
	Select y = new Select(driver.findElement(byear));
	y.selectByValue(year);
	}


	public void clickregister() {
		driver.findElement(registerbtn).click();
		
	}
	
		
		}
	

