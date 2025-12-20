package academy.argumentsparsers;

import java.nio.file.Path;
import java.util.Optional;

public class PathParser {

    public static Optional<Path> parsePath(String stringPath) {
        try {
            Path path = Path.of(stringPath);
            return Optional.of(path);

        } catch (Exception exception) {
            return Optional.empty();
        }
    }
}
