package com.aact.common;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.function.Consumer;

// 엑셀 공통
public final class Excel {

    private Excel() {
    }

    // 만들기
    public static byte[] write(String type, Consumer<XSSFWorkbook> body) {
        try (XSSFWorkbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            body.accept(wb);
            wb.write(bos);
            return bos.toByteArray();
        } catch (IOException ex) {
            throw new BizException(type, ex.getMessage());
        }
    }

    // 읽기 (base64)
    public static List<List<String>> readRows(String type, String file, String sheetName) {
        DataFormatter fmt = new DataFormatter();
        try (XSSFWorkbook wb = new XSSFWorkbook(new ByteArrayInputStream(Base64.getDecoder().decode(file)))) {
            List<List<String>> rows = new ArrayList<>();
            Sheet sheet = wb.getSheet(sheetName);
            for (int r = 0; sheet != null && r <= sheet.getLastRowNum(); r++) {
                Row row = sheet.getRow(r);
                List<String> cells = new ArrayList<>();
                for (int c = 0; row != null && c < row.getLastCellNum(); c++) {
                    cells.add(fmt.formatCellValue(row.getCell(c)).trim());
                }
                rows.add(cells);
            }
            return rows;
        } catch (IOException | IllegalArgumentException ex) {
            throw new BizException(type, "엑셀 파일을 읽을 수 없습니다.");
        }
    }

    // 시트 추가 (1행 제목)
    public static XSSFSheet addSheet(XSSFWorkbook wb, String name, List<String> heads, List<List<String>> rows) {
        XSSFSheet sheet = wb.createSheet(name);
        CellStyle headStyle = headStyle(wb);
        setRow(sheet, 0, heads);
        for (int c = 0; c < heads.size(); c++) {
            sheet.getRow(0).getCell(c).setCellStyle(headStyle);
            sheet.setColumnWidth(c, 16 * 256);
        }
        for (int r = 0; r < rows.size(); r++) setRow(sheet, r + 1, rows.get(r));
        return sheet;
    }

    // 칸 너비
    public static void setWidths(Sheet sheet, int... chars) {
        for (int c = 0; c < chars.length; c++) sheet.setColumnWidth(c, chars[c] * 256);
    }

    private static void setRow(Sheet sheet, int rowNum, List<String> values) {
        Row row = sheet.createRow(rowNum);
        for (int c = 0; c < values.size(); c++) row.createCell(c).setCellValue(values.get(c));
    }

    // 제목 스타일
    private static CellStyle headStyle(XSSFWorkbook wb) {
        Font bold = wb.createFont();
        bold.setBold(true);
        CellStyle style = wb.createCellStyle();
        style.setFont(bold);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    // 바탕색
    public static CellStyle fillStyle(XSSFWorkbook wb, int rgb) {
        XSSFCellStyle style = wb.createCellStyle();
        style.setFillForegroundColor(new XSSFColor(new byte[]{(byte) (rgb >> 16), (byte) (rgb >> 8), (byte) rgb}, null));
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        return style;
    }

    // 드롭다운
    public static void dropDown(XSSFSheet sheet, int col, int firstRow, int lastRow, XSSFSheet listSheet, int listCol,
                                List<String> names, String errTitle, String errMsg) {
        if (names.isEmpty() || lastRow < firstRow) return;
        for (int i = 0; i < names.size(); i++) {
            Row row = listSheet.getRow(i) == null ? listSheet.createRow(i) : listSheet.getRow(i);
            row.createCell(listCol).setCellValue(names.get(i));
        }
        String c = CellReference.convertNumToColString(listCol);
        String range = "'" + listSheet.getSheetName().replace("'", "''") + "'" + "!$" + c + "$1:$" + c + "$" + names.size();
        DataValidationHelper dv = sheet.getDataValidationHelper();
        DataValidation v = dv.createValidation(dv.createFormulaListConstraint(range), new CellRangeAddressList(firstRow, lastRow, col, col));
        v.setShowErrorBox(true);
        v.createErrorBox(errTitle, errMsg);
        sheet.addValidationData(v);
    }
}
