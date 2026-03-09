package Pack_1;

import org.testng.annotations.Test;

public class Class_1
{
	@Test(groups = "ST")
	public void test1()
	{
		System.out.println("create organisation ");
	}
	
	@Test(groups = "RT")
	public void test2()
	{
		System.out.println("create organisation with industry ");
	}

	@Test
	public void test3()
	{
		System.out.println("create organisation with address");
	}


}