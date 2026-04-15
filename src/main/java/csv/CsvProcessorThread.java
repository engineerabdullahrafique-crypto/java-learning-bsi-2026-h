package csv;

import dto.ProductDto;
import dto.ProductDtoCsv;

import java.util.List;

public class CsvProcessorThread extends Thread {

    private List<String> rows;
    private int start;
    private int end;
    private CsvResult result;

    public CsvProcessorThread(String name, List<String> rows, int start, int end, CsvResult result) {
        super(name);
        this.rows = rows;
        this.start = start;
        this.end = end;
        this.result = result;
    }

    @Override
    public void run() {

        System.out.println(getName() + " started...");

        for (int i = start; i < end; i++) {
            String row = rows.get(i);
            try {
//                String[] data = row.split(",");
                String[] data = row.split(",", -1);
                if (data.length < 16) {
                    System.out.println("Invalid row: " + row);
                    continue;
                }

                boolean isDefective = Boolean.parseBoolean(data[15]);

                System.out.println("Thread: " + getName() +
                        " | Raw: [" + data[15] + "] | Parsed: " + isDefective);

                ProductDtoCsv productDtoCsv = new ProductDtoCsv();
                productDtoCsv.setProductId(data[0]);
                productDtoCsv.setName(data[1]);
                productDtoCsv.setProductBrand(data[2]);
                productDtoCsv.setPrice(Double.parseDouble(data[3]));
                productDtoCsv.setQuantity(Integer.parseInt(data[4]));
                productDtoCsv.setWarranty(Integer.parseInt(data[5]));
                productDtoCsv.setProductType(data[6]);

                productDtoCsv.setScreenSizeLaptop(
                        data[7].isEmpty() ? null : Double.parseDouble(data[7])
                );
                productDtoCsv.setProcessor(data[8]);
                productDtoCsv.setRamAndStorage(data[9]);

                productDtoCsv.setBatteryCapacity(
                        data[10].isEmpty() ? null : Integer.parseInt(data[10])
                );
                productDtoCsv.setCameraMP(
                        data[11].isEmpty() ? null : Integer.parseInt(data[11])
                );

                productDtoCsv.setConnectorType(data[12]);
                productDtoCsv.setPortCount(
                        data[13].isEmpty() ? null : Integer.parseInt(data[13])
                );
                productDtoCsv.setCompatibleWith(data[14]);
//                productDtoCsv.setDefective(Boolean.parseBoolean(data[15].trim()));
                productDtoCsv.setDefective(isDefective);
                if (productDtoCsv.getProductId().isEmpty() ||
                        productDtoCsv.getName().isEmpty() ||
                        productDtoCsv.getPrice() < 0 ||
                        productDtoCsv.getQuantity() < 0) {
                    System.out.println("Invalid data skipped: " + row);
                    continue;
                }

                if (isDefective) {
                    result.getDefectiveList().add(productDtoCsv);
                } else {
                    result.getValidList().add(productDtoCsv);
                }

            } catch (Exception e) {
                System.out.println("Error in row: " + row);
            }
        }

        System.out.println(getName() + " finished.");
    }
}