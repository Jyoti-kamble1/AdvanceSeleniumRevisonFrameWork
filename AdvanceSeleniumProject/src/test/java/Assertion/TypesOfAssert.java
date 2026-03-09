package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TypesOfAssert 
{
	@Test
	public void test1()
	{
		System.out.println("===========test1 strated================");
		System.out.println("test1");
		System.out.println("test2");
		System.out.println("test3");
		Assert.assertEquals("test1", "test2");
		System.out.println("test4");
		System.out.println("test5");
		System.out.println("test6");
		System.out.println();
	}
	

	
	@Test
	public void test2()
	{

		System.out.println("=================test2 started=========================");
		System.out.println("test1");
		System.out.println("test2");
		System.out.println("test3");
		
		SoftAssert SA=new SoftAssert();
		SA.assertEquals("test2", "test3");
		
		System.out.println("test4");
		System.out.println("test5");
		System.out.println("test6");
		SA.assertAll();
	}

}
