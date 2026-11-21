package ma.enset.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonSerialzer<T> {

    public String serialize(T obj) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            String Json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
            return Json;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

}
