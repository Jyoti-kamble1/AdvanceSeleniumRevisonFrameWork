package Rivision;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class XmlFile
{
@Test
public void sampleTest(XmlTest test)
{
	System.out.println("execute sample test");
	System.out.println(test.getParameter("browser"));
	System.out.println(test.getParameter("url"));
}


}
