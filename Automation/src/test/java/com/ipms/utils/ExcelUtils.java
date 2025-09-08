package com.ipms.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    public static Object[][] readSheet(String resourcePath, String sheetName) {
    	 try (InputStream fis = new FileInputStream(resourcePath);
    	         Workbook workbook = new XSSFWorkbook(fis)) {

    	        // pick the first sheet instead of requiring a name
    	        Sheet sheet = workbook.getSheetAt(0);

    	        DataFormatter formatter = new DataFormatter();
    	        List<Object[]> rows = new ArrayList<>();

    	        int firstRowNum = sheet.getFirstRowNum();
    	        int lastRowNum = sheet.getLastRowNum();
    	        int startRow = firstRowNum + 1; // skip header row

    	        Row headerRow = sheet.getRow(firstRowNum);
    	        int cols = headerRow == null ? 0 : headerRow.getLastCellNum();

    	        for (int i = startRow; i <= lastRowNum; i++) {
    	            Row row = sheet.getRow(i);
    	            if (row == null) continue;

    	            Object[] rowData = new Object[cols];
    	            boolean allBlank = true;
    	            for (int c = 0; c < cols; c++) {
    	                Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
    	                String val = formatter.formatCellValue(cell);
    	                rowData[c] = val;
    	                if (!val.trim().isEmpty()) allBlank = false;
    	            }
    	            if (!allBlank) rows.add(rowData);
    	        }

    	        return rows.toArray(new Object[0][]);

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	        return null;
    	    }
    }
      

    private static Object getCellValue(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:  return cell.getStringCellValue();
            case NUMERIC: 
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                } else {
                    return cell.getNumericCellValue();
                }
            case BOOLEAN: return cell.getBooleanCellValue();
            case FORMULA: return cell.getCellFormula();
            case BLANK:   return "";
            default:      return "";
        }
    }
}



