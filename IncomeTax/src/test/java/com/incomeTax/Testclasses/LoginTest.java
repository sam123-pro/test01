package com.incomeTax.Testclasses;

import org.testng.annotations.Test;

import com.incomeTax.basetest.BaseTest;

public class LoginTest extends BaseTest {
	
	


	@Test
	public void empty_fields() {
		ap.Mylogin(" ", " ");
	}
	
	@Test
	public void invalidInputd() {
		ap.enteremail("admin");
		ap.enterpwd("Rudra@1234");
	}
	
}
