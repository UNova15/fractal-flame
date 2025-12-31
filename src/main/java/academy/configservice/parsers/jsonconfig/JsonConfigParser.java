package academy.configservice.parsers.jsonconfig;

import academy.configservice.parsers.ConfigParser;
import academy.dto.configs.AppConfig;
import academy.dto.configs.json.JsonConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonConfigParser implements ConfigParser {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonConfigParser.class);

    private String jsonConfig;
    private JsonConfigToAppConfigParser parser;

    public JsonConfigParser(String jsonConfig, JsonConfigToAppConfigParser parser) {
        this.jsonConfig = jsonConfig;
        this.parser = parser;
    }

    @Override
    public AppConfig parse() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonConfig config = mapper.readValue(jsonConfig, JsonConfig.class);

            return parser.parseJsonConfigToAppConfig(config);
        } catch (JsonProcessingException | IllegalArgumentException exception) {
            LOGGER.error("Ошибка парсинга JSON {}", jsonConfig);
            throw new IllegalArgumentException(exception);
        }
    }
}
