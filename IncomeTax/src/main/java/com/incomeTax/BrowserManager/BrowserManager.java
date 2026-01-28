package com.incomeTax.BrowserManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserManager {
	private	WebDriver driver;
public WebDriver launchBrowser(String browsername) {
	

	
	 browsername = browsername.toLowerCase();
	switch (browsername) {
	
	case "chrome":driver= new ChromeDriver();
	break;
	case "firefox":driver= new FirefoxDriver();
	break;
	case "edge":driver= new EdgeDriver();
	break;
	
	
	default:System.out.println("====Inavalid browser name===");
		break;
	}
	return driver;
	
}	
	
	
}
