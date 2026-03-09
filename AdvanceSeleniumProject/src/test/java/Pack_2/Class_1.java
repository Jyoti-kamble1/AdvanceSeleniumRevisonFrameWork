package Pack_2;

import org.testng.annotations.Test;

public class Class_1
{
	@Test(groups = "ST")
	public void test1()
	{
		System.out.println("create contact ");
	}
	
	@Test(groups = { "RT","ST"})
	public void test2()
	{
		System.out.println("create contact with name ");
	}

	@Test
	public void test3()
	{
		System.out.println("create contact with address");
	}


}
