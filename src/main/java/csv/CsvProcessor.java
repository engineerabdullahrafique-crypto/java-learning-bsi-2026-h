package csv;

import java.util.ArrayList;
import java.util.List;

public class CsvProcessor {

    private List<String[]> validRows = new ArrayList<>();
    private List<String[]> defectiveRows = new ArrayList<>();

    public void process(List<String[]> rows) {

        for (String[] data : rows) {

            try {
                if (data.length < 16) {
                    defectiveRows.add(data);
                    continue;
                }

                boolean isDefective = Boolean.parseBoolean(data[15]);

                if (isDefective) {
                    defectiveRows.add(data);
                    continue;
                }

                // Validation
                double price = Double.parseDouble(data[3]);
                int quantity = Integer.parseInt(data[4]);

                if (price < 0 || quantity < 0) {
                    defectiveRows.add(data);
                    continue;
                }

                if (data[0].isEmpty() || data[1].isEmpty()) {
                    defectiveRows.add(data);
                    continue;
                }

                validRows.add(data);

            } catch (Exception e) {
                defectiveRows.add(data);
            }
        }
    }

    public List<String[]> getValidRows() {
        return validRows;
    }

    public List<String[]> getDefectiveRows() {
        return defectiveRows;
    }
}