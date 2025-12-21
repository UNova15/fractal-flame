package academy.configservice.parsers.jsonconfig;

import academy.configservice.parsers.ConfigParser;
import academy.dto.AppConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonConfigParser implements ConfigParser {
    private String jsonConfig;

    public JsonConfigParser(String jsonConfig) {
        this.jsonConfig = jsonConfig;
    }

    public AppConfig parse() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonConfig, AppConfig.class);
        } catch (JsonProcessingException exception) {
            //логирование
            throw new IllegalArgumentException();
        }
    }
}
