package com.incomeTax.Testclasses;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.incomeTax.basetest.BaseTest;

public class VerificationTest extends BaseTest{
 
	@Test
public void verfiyCart() {
	String expectedtxt = "Cart";
	String actualtxt = ap.verifycartTxt();
	Assert.assertEquals(actualtxt, expectedtxt);
	Reporter.log("Verification of cart text is done",true);
	
}
	@Test
	public void verifyElements() {
		boolean verfiy1 = ap.verifywomenele();
		boolean verfiy2 = ap.verifytshirtEle();
		boolean verfiy3 = ap.verifyDressEle();
		boolean verfiy4 = ap.verifyBlogEle();
		boolean verfiy5 = ap.verfiysearchTF();
		Assert.assertTrue(verfiy1);
		Assert.assertTrue(verfiy2);
		Assert.assertTrue(verfiy3);
		Assert.assertTrue(verfiy4);
		Assert.assertTrue(verfiy5);
		
		
		
	}

}

