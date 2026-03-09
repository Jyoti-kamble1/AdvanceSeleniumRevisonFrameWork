package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;

public class Writetoxls {

    public static void main(String[] args) throws IOException {

        String path = "C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\Product.xlsx";

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");
        Row row = sh.getRow(0);
        Cell cel = row.getCell(1);
        System.out.println(row.getCell(1));
       System.out.println("by get cell val->"+cel.getStringCellValue());

        /* Get or create row
        Row row = sh.getRow(3);
        if (row == null) {
            row = sh.createRow(3);
        }

        // Get or create cell
        Cell cell = row.getCell(3);
        if (cell == null) {
            cell = row.createCell(3,CellType.STRING);
        }

        cell.setCellValue("cellType");

        FileOutputStream fos = new FileOutputStream(path);
        wb.write(fos);

        wb.close();
        fis.close();
        fos.close();

        System.out.println("Result written successfully");*/
    }
}
