package template;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVProcessor extends DataProcessor {
    private String inputFile;
    private String outputFile;
    private List<String[]> data = new ArrayList<>();

    public CSVProcessor(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    @Override
    protected void loadData() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            String line;
            while ((line = br.readLine()) != null) {
                data.add(line.split(","));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void transformData() {
        System.out.println("Transforming CSV data to uppercase");
        for (int i = 0; i < data.size(); i++) {
            String[] row = data.get(i);
            for (int j = 0; j < row.length; j++) {
                row[j] = row[j].toUpperCase();
            }
        }
    }

    @Override
    protected void saveData() {
        System.out.println("Saving transformed CSV to " + outputFile);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            for (String[] row : data) {
                bw.write(String.join(",", row));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
