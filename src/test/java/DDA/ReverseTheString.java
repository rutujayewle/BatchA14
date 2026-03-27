package DDA;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReverseTheString {
	@Test
	public void checkNumber() throws Exception {

	FileInputStream fis = new FileInputStream("C:\\Automation\\PrintOddEven.xlsx");

	                   Workbook wb = WorkbookFactory.create(fis);

	                    Sheet sh = wb.getSheet("Sheet1");

	                    int rows = sh.getPhysicalNumberOfRows();

	                         for(int i=0;i<rows;i++)
	                            {

	                        	 int num = (int) sh.getRow(i).getCell(0).getNumericCellValue();
	                            }
	                         }
}

