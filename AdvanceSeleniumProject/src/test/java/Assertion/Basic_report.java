package Assertion;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Basic_report 
{
	@Test
	public void test1()
	{
	
		Reporter.log("test1",true);
		Reporter.log("test2",true);
		Reporter.log("test3",true);
		Assert.assertEquals("test1", "test11");
		Reporter.log("test4",true);
		Reporter.log("test5",true);
		Reporter.log("test6",true);
	}
	

	
	@Test
	public void test2()
	{

		System.out.println("==========================================");
		Reporter.log("test1");
		Reporter.log("test2");
		Reporter.log("test3");
		
		SoftAssert SA=new SoftAssert();
		
		SA.assertEquals("test2", "test3");
		
		Reporter.log("test4");
		Reporter.log("test5");
		Reporter.log("test6");
		SA.assertAll();
	}

}
