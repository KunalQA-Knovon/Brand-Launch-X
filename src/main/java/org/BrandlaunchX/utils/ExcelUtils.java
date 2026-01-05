package org.BrandlaunchX.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    public static Object[][] extractData(String filePath, String sheetName){
        try(FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis))
        {
            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            if (rowCount < 2) {
                return new Object[0][0];
            }
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

            Object[][] obj = new Object[rowCount-1][colCount];

            for(int i=1; i<rowCount; i++){
                Row row = sheet.getRow(i);
                if (row == null) continue;
                for(int j=0; j<colCount; j++){
                   Cell cell = row.getCell(j);
                   obj[i-1][j] = getCellValue(cell);
                }
            }
            fis.close();
            workbook.close();
            return obj;

        }catch(IOException exception){
            throw new RuntimeException(exception);
        }
    }

    private static Object getCellValue(Cell cell){

        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()){
            case STRING : {
                return cell.getStringCellValue();
            }
            case BOOLEAN: {
                return String.valueOf(cell.getBooleanCellValue());
            }
            case NUMERIC : {
                if (DateUtil.isCellDateFormatted(cell)) {
                    DataFormatter formatter = new DataFormatter();
                    return formatter.formatCellValue(cell);
                }
                return String.valueOf((int)cell.getNumericCellValue());

            }
            case BLANK:
            default:
                return "";
        }
    }

}
