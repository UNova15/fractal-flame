package academy;

import academy.dto.Config;
import academy.parsers.ConfigParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonConfigParser {
    private Path configPath;

    public JsonConfigParser(Path path){
        this.configPath = path;
    }

    public Config read(){
        try{
            String jsonConfig = Files.readString(configPath);
            return ConfigParser.parseJsonConfig(jsonConfig);
        }catch(IOException exception){
            throw new IllegalArgumentException();
        }
    }
}
