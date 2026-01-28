package com.incomeTax.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AuthenticationPage {
	private WebDriver driver;
	
	final private By emailTF = By.id("email");
	final private By passTF = By.id("passwd");
	final private By signbtn = By.id("SubmitLogin");
	
	//Elements for verification
	
	final private By carttext = By.xpath("//b[.='Cart']");
	final private By womenele = By.xpath("//a[@title='Women']");
	final private By dressesele = By.xpath("(//a[.='Dresses'])[2]") ;
	final private By shirtele = By.xpath("(//a[.='T-shirts'])[2]");
	final private By  blogele = By.xpath("//a[.='Blog']");
	final private By searchiconBtn = By.xpath("//button[@name='submit_search']");
	final private By searhTF = By.xpath("//input[@placeholder='Search']");
	
	 public AuthenticationPage(WebDriver driver){
		this.driver = driver;
	}
	
public void enteremail(String mailValue) {
	driver.findElement(emailTF).sendKeys(mailValue);
}

public void enterpwd(String pwdvalue) {
	driver.findElement(passTF).sendKeys(pwdvalue);
}

public void  clicksign() {
	driver.findElement(signbtn).click();
}

public void Mylogin(String mailValue, String pwdvalue) {
	driver.findElement(emailTF).sendKeys(mailValue);
	driver.findElement(passTF).sendKeys(pwdvalue);
	driver.findElement(signbtn).click();
	
}

public String verifycartTxt() {
String carttxtvalue = driver.findElement(carttext).getText();
System.out.println("The cart text is :"+carttxtvalue);
return carttxtvalue;
	}

public boolean verifywomenele() {
	return driver.findElement(womenele).isDisplayed();
	}

 public boolean verifyDressEle() {
	 return driver.findElement(dressesele).isDisplayed();
	}

 public boolean verifytshirtEle() {
	 return driver.findElement(shirtele).isDisplayed();
	}

 public boolean verifyBlogEle() {
	 return driver.findElement(blogele).isDisplayed();
	}

 public void searcheleBtn() {
	WebElement ele = driver.findElement(searchiconBtn);
	if(ele.isDisplayed()){
		System.out.println("The search ele is displayed");
		if(ele.isEnabled()){
			System.out.println("The search ele is enabled");
		}
		else {
			System.out.println("The search ele is disabled");
		}
	}
		else {
			System.out.println("The search ele is not displayed");
		}
	}
public boolean verfiysearchTF() {
return	driver.findElement(searhTF).isDisplayed();
	
}

	
}

	






 
 

