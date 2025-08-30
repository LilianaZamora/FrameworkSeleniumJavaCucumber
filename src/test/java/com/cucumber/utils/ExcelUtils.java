package com.cucumber.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelUtils {

    // Método que lee una fila disponible del Excel y la marca como "Usado"
    public static Map<String, String> loadAvailableRecordAndMarkUsed(String rutaArchivo) {
        Map<String, String> readLoad = new HashMap<>();

        try (
            // Abrir el archivo Excel
            FileInputStream fis = new FileInputStream(rutaArchivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
        ) {
            // Obtener la primera hoja del archivo
            Sheet sheet = workbook.getSheetAt(0);

            // Leer la fila de encabezado (primera fila)
            Row header = sheet.getRow(0);

            // Buscar el índice de la columna "Estado"
            int statusColum = getColumnIndex(header, "Estado");

            // Si no encuentra la columna "Estado", mostrar error y salir
            if (statusColum == -1) {
                System.err.println("The 'Estado' column was not found.");
                return readLoad;
            }

            // Recorrer filas a partir de la segunda (índice 1)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                // Obtener celda de la columna "Estado"
                Cell statusCell = row.getCell(statusColum);
                if (statusCell == null) continue;

                statusCell.setCellType(CellType.STRING);
                String status = statusCell.getStringCellValue().trim();

                // Si la fila está disponible
                if ("Disponible".equalsIgnoreCase(status)) {

                    // Recorrer todas las columnas y leer sus valores
                    for (int j = 0; j < header.getLastCellNum(); j++) {
                        String key = header.getCell(j).getStringCellValue().trim();
                        Cell valueCell = row.getCell(j);
                        if (valueCell == null) continue;

                        valueCell.setCellType(CellType.STRING);
                        String value = valueCell.getStringCellValue().trim();
                        readLoad.put(key, value);
                    }

                    // 💡 Aquí podrías marcar el estado como "Usado" y guardar el archivo si lo deseas

                    break; // Ya encontró una fila, salir del bucle
                }
            }

        } catch (Exception e) {
            e.printStackTrace(); // Manejar errores
        }

        return readLoad;
    }

    // Método auxiliar para obtener el índice de una columna por nombre
    private static int getColumnIndex(Row header, String columName) {
        for (int i = 0; i < header.getLastCellNum(); i++) {
            Cell cell = header.getCell(i);
            if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase(columName)) {
                return i;
            }
        }
        return -1;
    }
    
    // Este método busca el primer registro con estado Disponible y lo cambia a estado Usado
    public static void setFirstAvailableAsUsed(String rutaArchivo) {
        try (FileInputStream fis = new FileInputStream(new File(rutaArchivo));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row header = sheet.getRow(0);
            int colStatus = -1;

            // Buscar la columna "Estado"
            for (int i = 0; i < header.getLastCellNum(); i++) {
                Cell cell = header.getCell(i);
                if (cell != null && cell.getCellType() == CellType.STRING &&
                        cell.getStringCellValue().trim().equalsIgnoreCase("Estado")) {
                    colStatus = i;
                    break;
                }
            }

            if (colStatus == -1) return;  // Si no se encuentra la columna, salir

            // Buscar la primera fila con estado "Disponible"
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row fila = sheet.getRow(i);
                if (fila == null) continue;

                Cell statusCell = fila.getCell(colStatus);
                if (statusCell == null) continue;

                statusCell.setCellType(CellType.STRING);
                String status = statusCell.getStringCellValue().trim();

                if ("Disponible".equalsIgnoreCase(status)) {
                    statusCell.setCellValue("Usado");

                    // Guardar los cambios
                    fis.close();  // Cerrar lectura antes de escribir
                    try (FileOutputStream fos = new FileOutputStream(new File(rutaArchivo))) {
                        workbook.write(fos);
                    }
                    break;  //Solo cambiamos el primero
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}