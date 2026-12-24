package com.lovish.tradingscanner.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.dto.ScannerResultDto;
import java.util.*;

@Service
public class ExcelExportServiceImpl implements ExcelExportService {
	@Override
	public ByteArrayInputStream exportScannerResults(List<ScannerResultDto> results) {

		try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

			Sheet sheet = workbook.createSheet("Scanner Results");

			// =========================
			// HEADER STYLE
			// =========================

			CellStyle headerStyle = workbook.createCellStyle();

			Font headerFont = workbook.createFont();
			headerFont.setBold(true);

			headerStyle.setFont(headerFont);

			// =========================
			// STOCK TABLE HEADER
			// =========================

			Row headerRow = sheet.createRow(0);

			String[] headers = { "Symbol", "Stock Name", "Current Price", "% Change", "Volume" };

			for (int i = 0; i < headers.length; i++) {

				Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(headerStyle);
			}

			// =========================
			// STOCK DATA
			// =========================

			int rowNumber = 1;

			if (results != null) {

				for (ScannerResultDto result : results) {

					Row row = sheet.createRow(rowNumber++);

					// 0: Symbol
					row.createCell(0).setCellValue(safeString(result.getSymbol()));

					// 1: Stock Name
					row.createCell(1).setCellValue(safeString(result.getStockName()));

					// 2: Current Price
					setDoubleCell(row.createCell(2), result.getCurrentPrice());

					// 3: Percent Change
					setDoubleCell(row.createCell(3), result.getPercentChange());

					// 4: Volume
					setLongCell(row.createCell(4), result.getVolume());
				}
			}

			// =========================
			// AUTO-FIT COLUMN WIDTH
			// =========================

			for (int i = 0; i < headers.length; i++) {
				sheet.autoSizeColumn(i);
			}

			// =========================
			// WRITE EXCEL
			// =========================

			workbook.write(outputStream);

			return new ByteArrayInputStream(outputStream.toByteArray());

		} catch (IOException e) {

			throw new RuntimeException("Failed to export scanner results to Excel", e);
		}
	}

	private String safeString(String value) {

		return value != null ? value : "";
	}

	private void setDoubleCell(Cell cell, Double value) {

		if (value != null) {
			cell.setCellValue(value);
		} else {
			cell.setBlank();
		}
	}

	private void setLongCell(Cell cell, Long value) {

		if (value != null) {
			cell.setCellValue(value);
		} else {
			cell.setBlank();
		}
	}
}