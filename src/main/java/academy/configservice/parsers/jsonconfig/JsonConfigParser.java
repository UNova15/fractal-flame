package academy.configservice.parsers.jsonconfig;

import academy.configservice.parsers.ConfigParser;
import academy.dto.AppConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonConfigParser implements ConfigParser {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonConfigParser.class);

    private String jsonConfig;

    public JsonConfigParser(String jsonConfig) {
        this.jsonConfig = jsonConfig;
    }

    public AppConfig parse() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonConfig, AppConfig.class);
        } catch (JsonProcessingException exception) {
            LOGGER.error("Ошибка парсинга JSON {}", jsonConfig);
            throw new IllegalArgumentException();
        }
    }
}
