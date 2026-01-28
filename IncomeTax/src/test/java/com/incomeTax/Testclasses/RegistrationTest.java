package com.incomeTax.Testclasses;

import org.testng.annotations.Test;

import com.incomeTax.basetest.BaseTest;

public class RegistrationTest extends BaseTest {

	@Test
	public void enterinput() {
		rp.enteremail("vaishnavivaishnavikatagi@gmail.com");
		rp.clickCreate();

		rp.clickCB();
		rp.enterFN("Rudra");
		rp.enterLN("muni");
		rp.enterpwd("guru@1234");
		rp.selectDOB("19", "7", "2001");
		rp.clickregister();
	}
	
	
}