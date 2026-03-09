package PropertiesFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Cell;

public class XmlFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException 
	{
		//1.get xml path location
		FileInputStream fis=new FileInputStream("C:\\Users\\Jyoti\\Desktop\\TekPyramid\\testScriptData.xlsx");
		
		//2.open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//3.get control of sheet
		Sheet sh=wb.getSheet("Login");
		
		//4. get control of first row
		Row row =sh.getRow(1);
		
		//5.get the control of cell
		Cell cel= row.getCell(0);
		Cell cel1=row.getCell(1);
		Cell cel2=row.getCell(2);
		
		//6.get cell value
		String data=cel.getStringCellValue();
		String data1=cel1.getStringCellValue();
		double data2=cel2.getNumericCellValue();
				
		System.out.println(data+"pass"+data1+"  "+data2);  
		wb.close();
		
		

	}

}
