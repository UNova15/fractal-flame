package academy.configservice.parsers.jsonconfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonReader {
    private static final Logger LOGGER = LoggerFactory.getLogger(JsonReader.class);
    private Path configPath;

    public JsonReader(String path) {
        this.configPath = Path.of(path);
    }

    public String read() {
        try {
            return Files.readString(configPath);
        } catch (IOException exception) {
            LOGGER.error("Ошибка чтения JSON файла {}", configPath);
            throw new IllegalArgumentException(exception);
        }
    }
}
