package academy.configservice.parsers;

import academy.dto.configs.AppConfig;

public interface ConfigParser {
    AppConfig parse();
}
