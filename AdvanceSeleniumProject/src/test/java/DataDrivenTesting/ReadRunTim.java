package DataDrivenTesting;

import org.testng.annotations.Test;


public class ReadRunTim 
{
	@Test
	public void readRunTime( )
	{
		String BROWSER=System.getProperty("browser");
		String URL=System.getProperty("url");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		
		System.out.println("test ng");
		
		System.out.println("browser data browser===>"+BROWSER);
		System.out.println("browser data url===>"+URL);
		System.out.println("browser data username===>"+USERNAME);
		System.out.println("browser data password===>"+PASSWORD);
		
	}

}
