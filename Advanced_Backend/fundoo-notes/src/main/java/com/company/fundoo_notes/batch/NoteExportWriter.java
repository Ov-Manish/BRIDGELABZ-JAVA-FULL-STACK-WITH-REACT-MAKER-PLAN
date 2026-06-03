package com.company.fundoo_notes.batch;

import com.company.fundoo_notes.dto.note.NoteResponseDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.io.FileOutputStream;
import java.io.IOException;

// Writer takes processed DTOs and writes them to Excel
// Apache POI creates .xlsx files
// Spring Batch calls this for each chunk of 10 items
@Component
public class NoteExportWriter implements ItemWriter<NoteResponseDTO> {

    @Override
    public void write(Chunk<? extends NoteResponseDTO> chunk) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Notes");

            // Header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Title");
            header.createCell(2).setCellValue("Content");
            header.createCell(3).setCellValue("State");
            header.createCell(4).setCellValue("Pinned");
            header.createCell(5).setCellValue("Created At");

            // Data rows
            int rowNum = 1;
            for (NoteResponseDTO note : chunk.getItems()) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(note.getId());
                row.createCell(1).setCellValue(note.getTitle());
                row.createCell(2).setCellValue(
                        note.getContent() != null ? note.getContent() : "");
                row.createCell(3).setCellValue(note.getState());
                row.createCell(4).setCellValue(note.isPinned());
                row.createCell(5).setCellValue(
                        note.getCreatedAt() != null
                                ? note.getCreatedAt().toString() : "");
            }

            // Write to file
            try (FileOutputStream fos =
                         new FileOutputStream("notes_export.xlsx")) {
                workbook.write(fos);
            }

            System.out.println("Excel export written: " + chunk.size() + " notes");
        } catch (IOException e) {
            throw new RuntimeException("Failed to write Excel export", e);
        }
    }
}
