package PropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		// 1. create java object of xml file
		FileInputStream fis = new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\testScriptData.xlsx");
		
		//2. open workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//3.get control on sheet
		Sheet sh = wb.getSheet("product");
		
		int rowCount = sh.getLastRowNum();
		
		for(int i=0;i<=rowCount;i++)
		{
			//4. get control on row
				Row row = sh.getRow(i);
			//5.get control on cell
				Cell cel = row.getCell(0);
				Cell cel1 = row.getCell(1);
			//6.get cell value
				String data=cel.getStringCellValue();
				String data1=cel1.getStringCellValue();
		    //7. print data on console
		        System.out.println(data+"  "+data1);
		}
	}

}
