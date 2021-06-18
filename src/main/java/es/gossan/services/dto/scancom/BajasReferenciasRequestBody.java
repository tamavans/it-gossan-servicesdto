package es.gossan.services.dto.scancom;

import java.util.List;
import java.util.Map;

public class BajasReferenciasRequestBody {
    private List<Map<String, String>> data;

    public BajasReferenciasRequestBody() {

    }

    public List<Map<String, String>> getData() {
        return data;
    }

    public void setData(List<Map<String, String>> data) {
        this.data = data;
    }
}
