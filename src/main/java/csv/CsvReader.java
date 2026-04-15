package csv;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public List<String> read(String fileName) {

        List<String> rows = new ArrayList<>();

        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);

            if (is == null) {
                System.out.println("File not found!");
                return rows;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            String line;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {

                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                rows.add(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rows;
    }
}