package csv;

import dto.ProductDto;
import dto.ProductDtoCsv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CsvResult {

    private List<ProductDtoCsv> validList = Collections.synchronizedList(new ArrayList<>());

    private List<ProductDtoCsv> defectiveList = Collections.synchronizedList(new ArrayList<>());

    public List<ProductDtoCsv> getValidList() {
        return validList;
    }

    public List<ProductDtoCsv> getDefectiveList() {
        return defectiveList;
    }
}