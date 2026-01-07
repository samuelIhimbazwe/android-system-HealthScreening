package com.example.healthscreening.data;

import android.content.Context;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReportExporter {

    public static File exportScreeningsToExcel(
            Context context,
            List<StudentScreeningRow> rows,
            long startMillis,
            long endMillis
    ) throws Exception {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Screenings");

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        String[] headers = {
                "Student ID", "Name", "Class", "Gender",
                "Height", "Weight",
                "Vision Left", "Vision Right",
                "Hygiene", "Deworming",
                "Observations", "Screening Date"
        };
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        int rowIndex = 1;
        for (StudentScreeningRow r : rows) {
            Row row = sheet.createRow(rowIndex++);
            int col = 0;
            row.createCell(col++).setCellValue(r.studentId);
            row.createCell(col++).setCellValue(r.name);
            row.createCell(col++).setCellValue(r.className);
            row.createCell(col++).setCellValue(r.gender);
            row.createCell(col++).setCellValue(r.height);
            row.createCell(col++).setCellValue(r.weight);
            row.createCell(col++).setCellValue(r.visionLeft);
            row.createCell(col++).setCellValue(r.visionRight);
            row.createCell(col++).setCellValue(r.hygieneStatus);
            row.createCell(col++).setCellValue(r.dewormingStatus);
            row.createCell(col++).setCellValue(r.observations);
            row.createCell(col++).setCellValue(df.format(new Date(r.createdAt)));
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        String startStr = df.format(new Date(startMillis));
        String endStr = df.format(new Date(endMillis));
        String fileName = "screening_report_" + startStr + "_to_" + endStr + ".xlsx";

        File dir = new File(context.getExternalFilesDir(null), "reports");
        if (!dir.exists()) dir.mkdirs();
        File outFile = new File(dir, fileName);

        FileOutputStream fos = new FileOutputStream(outFile);
        workbook.write(fos);
        fos.close();
        workbook.close();

        return outFile;
    }
}
