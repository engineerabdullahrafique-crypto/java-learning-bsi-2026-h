package csv;

import dto.ProductDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CsvResult {

    private List<ProductDto> validList = Collections.synchronizedList(new ArrayList<>());

    private List<ProductDto> defectiveList = Collections.synchronizedList(new ArrayList<>());

    public List<ProductDto> getValidList() {
        return validList;
    }

    public List<ProductDto> getDefectiveList() {
        return defectiveList;
    }
}