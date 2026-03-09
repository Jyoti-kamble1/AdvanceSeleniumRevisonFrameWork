package PropertiesFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

import org.apache.poi.ss.usermodel.*;

public class RandomNum {

    public static void main(String[] args) throws IOException {

        String path = "C:\\Users\\Jyoti\\Desktop\\TekPyramid\\DataDrivenTesting\\randomNumber.xlsx";

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");

        Random rn = new Random();

        for (int i = 1; i <= 10; i++) {

            Row row = sh.getRow(i);
            if (row == null) {
                row = sh.createRow(i);
            }

            Cell cell = row.getCell(0);
            if (cell == null) {
                cell = row.createCell(0);
            }

            int random = rn.nextInt(1000); // random number
            cell.setCellValue("Test_" + random);
        }

        FileOutputStream fos = new FileOutputStream(path);
        wb.write(fos);

        wb.close();
        fis.close();
        fos.close();

        System.out.println("Random numbers written successfully");
    }
}
