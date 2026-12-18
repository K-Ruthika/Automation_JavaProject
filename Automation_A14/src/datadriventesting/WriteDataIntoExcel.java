<<<<<<< HEAD
package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataIntoExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		FileInputStream fis=new FileInputStream("./data/testscript.xlsx");
         Workbook wb = WorkbookFactory.create(fis);
         String value = wb.getSheet("sheet1").getRow(1).getCell(1).getStringCellValue();
         System.out.println(value);
         wb.getSheet("sheet1").getRow(1).getCell(1).setCellValue("Mahalakshmi");
        // wb.createSheet("sheet2").createRow(1).createCell(1).setCellValue("Yellow");
         FileOutputStream fos=new FileOutputStream("./data/testscript.xlsx");
         wb.write(fos);
	}

}
=======
package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataIntoExcel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("./data/testscript.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
//	wb.getSheet("Sheet1").getRow(1).getCell(1).setCellValue("Batman");
//	wb.getSheet("Sheet1").getRow(0).createCell(4).setCellValue("Villain");
//	wb.getSheet("Sheet1").getRow(1).createCell(4).setCellValue("Joker");
//	wb.getSheet("Sheet1").createRow(2).createCell(1).setCellValue("Spider Man");
	wb.createSheet("Sheet3").createRow(1).createCell(4).setCellValue("Ro-Ko");
	FileOutputStream fos=new FileOutputStream("./data/testscript.xlsx");
	wb.write(fos);
}
}
>>>>>>> branch 'master' of https://github.com/K-Ruthika/Automation_JavaProject.git
