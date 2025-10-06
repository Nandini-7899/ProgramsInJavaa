package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionTest {

@Test	
public void hardAssertion()
{
	System.out.println("Hard Assertion is successfull");
	Assert.assertEquals("A", "A");
	System.out.println("Hard Assertion is successfull");
}
	
}
