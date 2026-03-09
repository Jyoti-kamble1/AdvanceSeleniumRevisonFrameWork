package PropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFormXlsCond {

	public static void main(String[] args) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		String Expected_Data="tc_01";
		String data="";
		String data1="";
		String data2="";
		String data3="";
		boolean flag=false;
		
		for(int i=0;i<=sh.getLastRowNum();i++)
		{
			data = sh.getRow(i).getCell(0).toString();
			if(Expected_Data.equals(data))
		     {
				flag=true;
				data3=sh.getRow(i).getCell(0).toString();
				data1=sh.getRow(i).getCell(1).toString();
				data2=sh.getRow(i).getCell(2).toString();

		     }
		}
		
		if(flag==true)
		{
		System.out.println(data3 +"   "+ data1 +"   "+data2);	
		}
		else
		{
			System.out.println(Expected_Data+"NotAvilable");
		}
	}

}
