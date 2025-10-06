package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAssertions {
	
	int Expected=6;
	int Actual=5;
	@Test
	public void assertionTest()
	{
	
	//Assert.assertEquals(Expected, Actual, "Both are equal");	
	//Assert.assertNotEquals(Expected, Actual, "Both are not equal");	
	//Assert.assertTrue(Actual>2, "true");
		//Assert.assertFalse(Actual<2, "false");
		//Assert.assertNull(Actual, "Object is null");
		Assert.assertNotNull(Actual, "Object is not null");
	}

}
