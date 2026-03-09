package Listener;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Listener.ListImpClass.class)
public class CreateOrgTest extends BaseClass
{
@Test
public void creteOrg()
{
	System.out.println("test1");
	System.out.println("test2");
	String actTitle=driver.getTitle();
	Assert.assertEquals(actTitle, "Home");
	System.out.println("test3");
	System.out.println("test4");
}
	
}
