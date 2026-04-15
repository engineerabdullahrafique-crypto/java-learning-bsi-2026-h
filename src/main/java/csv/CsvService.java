package service;

import java.io.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CsvService {

    private ExecutorService executor = Executors.newFixedThreadPool(3);

    public void loadCsvFromResources(String fileName) {

        try {
            InputStream inputStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream(fileName);

            if (inputStream == null) {
                System.out.println("File not found in resources!");
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            reader.readLine(); // skip header

            String line;
            while ((line = reader.readLine()) != null) {

                String finalLine = line;

                executor.submit(() -> processRow(finalLine));
            }

            executor.shutdown();
            System.out.println("CSV processing started...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processRow(String line) {
        String[] data = line.split(",");

        try {
            String productId = data[0];
            String name = data[1];
            String brand = data[2];
            double price = Double.parseDouble(data[3]);
            int quantity = Integer.parseInt(data[4]);
            int warranty = Integer.parseInt(data[5]);
            String type = data[6];
            boolean isDefective = Boolean.parseBoolean(data[15]);

            if (isDefective) {
                System.out.println("Defective skipped: " + productId);
                return;
            }

            switch (type) {

                case "LAPTOP":
                    handleLaptop(data);
                    break;

                case "PHONE":
                    handlePhone(data);
                    break;

                case "ACCESSORY":
                    handleAccessory(data);
                    break;

                default:
                    System.out.println("Unknown type: " + type);
            }

        } catch (Exception e) {
            System.out.println("Invalid row skipped: " + line);
        }
    }

    private void handleLaptop(String[] data) {
        System.out.println("Processing Laptop: " + data[0]);
    }

    private void handlePhone(String[] data) {
        System.out.println("Processing Phone: " + data[0]);
    }

    private void handleAccessory(String[] data) {
        System.out.println("Processing Accessory: " + data[0]);
    }
}