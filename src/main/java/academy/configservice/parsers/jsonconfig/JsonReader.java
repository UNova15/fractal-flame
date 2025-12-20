package academy.configservice.parsers.jsonconfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonReader {
    private Path configPath;

    public JsonReader(String path) {
        this.configPath = Path.of(path);
    }

    public String read() {
        try {
            return Files.readString(configPath);
        } catch (IOException exception) {
            //логирование
            throw new IllegalArgumentException();
        }
    }
}
