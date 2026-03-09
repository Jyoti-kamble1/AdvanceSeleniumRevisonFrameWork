package Listener;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListImpClass implements ITestListener,ISuiteListener
{
	public void onStart(ISuite suite)
	{
		System.out.println("report confog");
	}
	public void onFinish(ISuite suite)
	{
		System.out.println("report backup");
	}
	public void onTestStrat(ITestResult result)
	{
		System.out.println("============="+result.getMethod().getMethodName()+"=========start=========");
	}
	public void onTestEnd(ITestResult result)
	{
		System.out.println("============="+result.getMethod().getMethodName()+"=========end=========");
	}
	public void onTestFailure(ITestResult result)
	{
		String test_name=result.getMethod().getMethodName();
		TakesScreenshot tk=(TakesScreenshot)BaseClass.sdriver;
		File scr=tk.getScreenshotAs(OutputType.FILE);
		File target=new File("./ScreenShot/"+test_name+".png");
		
		try {
			org.openqa.selenium.io.FileHandler.copy(scr, target);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}



}
