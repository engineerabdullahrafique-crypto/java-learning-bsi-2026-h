package csv;

import dto.ProductDto;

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

                ProductDto dto = new ProductDto();
                dto.setProductId(data[0]);
                dto.setName(data[1]);
                dto.setQuantity(Integer.parseInt(data[4]));
                dto.setWarranty(Integer.parseInt(data[5]));
                dto.setProductType(data[6]);

                if (isDefective) {
                    result.getDefectiveList().add(dto);
                } else {
                    result.getValidList().add(dto);
                }

            } catch (Exception e) {
                System.out.println("Error in row: " + row);
            }
        }

        System.out.println(getName() + " finished.");
    }
}