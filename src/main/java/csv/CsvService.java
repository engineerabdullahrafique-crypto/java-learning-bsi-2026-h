package csv;

import dto.ProductDto;
import dto.ProductDtoCsv;
import service.ProductService;
import service.ProductServiceImpl;

import java.util.List;

public class CsvService {
    private ProductService productService = new ProductServiceImpl();

    public void processCsv(String fileName) {

        CsvReader reader = new CsvReader();
        List<String> rows = reader.read(fileName);

        if (rows.isEmpty()) {
            System.out.println("No data found.");
            return;
        }

        CsvResult result = new CsvResult();

        int totalRows = rows.size();
        int mid = totalRows / 2;


        CsvProcessorThread t1 = new CsvProcessorThread("Thread-1", rows, 0, mid, result);
        CsvProcessorThread t2 = new CsvProcessorThread("Thread-2", rows, mid, totalRows, result);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Valid Products: " + result.getValidList().size());
        System.out.println("Defective Products: " + result.getDefectiveList().size());
        for (ProductDtoCsv productDtoCsv : result.getValidList()) {
            productService.saveFromCsv(productDtoCsv);
        }
    }
}