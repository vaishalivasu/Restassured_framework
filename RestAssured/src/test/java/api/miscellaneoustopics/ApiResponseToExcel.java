package api.miscellaneoustopics;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class ApiResponseToExcel {
    public static void main(String[] args) {
        // Step 1: Make the API request
        Response response = RestAssured.get("http://49.249.28.218:8091/projects");

        // Step 2: Parse the response as JSON
        JsonArray jsonArray = JsonParser.parseString(response.getBody().asString()).getAsJsonArray();

        // Step 3: Create a new Excel workbook and sheet
        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("API Response");

        // Step 4: Write headers to the Excel sheet (modify according to your JSON structure)
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("projectName");
        headerRow.createCell(1).setCellValue("projectId");
        headerRow.createCell(2).setCellValue("createdBy");
        headerRow.createCell(3).setCellValue("status");
        headerRow.createCell(4).setCellValue("teamSize");
        headerRow.createCell(5).setCellValue("createdOn");     // Add more headers as needed

        // Step 5: Iterate over the JSON array and write data to the sheet
        int rowCount = 1; // Start from the second row (1) since the first row is for headers
        for (int i = 0; i < jsonArray.size(); i++) {
            JsonObject jsonObject = jsonArray.get(i).getAsJsonObject();
            Row row = sheet.createRow(rowCount++);

            // Modify these to match your JSON keys
            row.createCell(0).setCellValue(jsonObject.get("projectName").getAsString());
            row.createCell(1).setCellValue(jsonObject.get("projectId").getAsString());
            row.createCell(2).setCellValue(jsonObject.get("createdBy").getAsString());
            row.createCell(3).setCellValue(jsonObject.get("status").getAsString());
            row.createCell(4).setCellValue(jsonObject.get("teamSize").getAsString());
            row.createCell(5).setCellValue(jsonObject.get("createdOn").getAsString());
        }

        // Step 6: Write the data to an Excel file
        try (FileOutputStream outputStream = new FileOutputStream("ApiResponseToExcel.xlsx")) {
            workbook.write(outputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Step 7: Closing the workbook
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Response stored in ApiResponseToExcel.xlsx");
    }
}



