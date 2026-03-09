package DataDrivenTesting;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromTestNGXml 
{
	@Test
	public void sampleTest(XmlTest test)
	{
		System.out.println("execue sample test");
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
	}
}
