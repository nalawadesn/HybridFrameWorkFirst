package com.hybrid.framework.utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.text.DateFormatter;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelUtils {
	

	public static Object[][] getData(String SheetName)
	{
		List<Object[]> data=new ArrayList<>();
		
	
		try
		{
			FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"/src/main/resource/Credentials.xlsx");
			Workbook workBook=new XSSFWorkbook(file);
			Sheet sheet=workBook.getSheet(SheetName);
			DataFormatter dataFormat=new DataFormatter();
			Iterator<Row> rows=sheet.iterator();
			rows.next();
			 if (!rows.hasNext()) {
	                workBook.close();
	                return new Object[0][0]; // empty sheet
	            }
			 
			while(rows.hasNext())
			{
				Row row=rows.next();
				int cols=row.getPhysicalNumberOfCells();
				Object[] rowData=new Object[cols];
				for(int i=0;i<cols;i++)
				{
					Cell cell=row.getCell(i);
					String value=(cell==null)?" ":dataFormat.formatCellValue(cell);
					rowData[i]=value;
				}
				data.add(rowData);
				
	     	}
			workBook.close();
		}
		catch(Exception e)
		{
			System.out.println("Error in File");
			e.printStackTrace();
		}
		
		return data.toArray(new Object[0][]);
	}
}
