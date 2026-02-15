package com.mycompany.question2;

import java.io.*;


public class Processes {
    public String load(String filename) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
        return content.toString();
    }
    public void save(String filename, String heading, String[][] reportData){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Write heading
            writer.write(heading);
            writer.newLine();

            // Write opening separator
            writer.write("****************************************");
            writer.newLine();

            // Write each row of the report
            for (String[] row : reportData) {
                writer.write(String.join(" | ", row));
                writer.newLine();
            }

            // Write closing separator
            writer.write("****************************************");
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving formatted report to file: " + e.getMessage());
        }
    }
    public void clear(){
        
    }
    
}
