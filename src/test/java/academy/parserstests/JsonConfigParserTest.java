package academy.parserstests;

import static org.junit.jupiter.api.Assertions.*;

import academy.TestsUtil;
import academy.configservice.parsers.jsonconfig.JsonConfigParser;
import academy.configservice.parsers.jsonconfig.JsonConfigToAppConfigParser;
import academy.dto.configs.AppConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class JsonConfigParserTest {

    @TempDir
    Path path;

    void writeJsonToTempDir(String json, String name) throws IOException {
        Path newPath = path.resolve(name);
        Files.createFile(newPath);
        Files.writeString(newPath, json);
    }

    @Test
    void parse_giveValidJsonConfig_returnAppConfig() throws IOException {
        String jsonContent = "{\n" + "    \"size\": {\n"
                + "        \"width\": 1920,\n"
                + "        \"height\": 1080\n"
                + "    },\n"
                + "    \"iteration_count\": 2500,\n"
                + "    \"output_path\": \"result.png\",\n"
                + "    \"threads\": 1,\n"
                + "    \"seed\": 5,\n"
                + "    \"functions\": [\n"
                + "        {\n"
                + "            \"name\": \"spherical\",\n"
                + "            \"weight\": 1.5\n"
                + "        }\n"
                + "    ],\n"
                + "    \"affine_params\": [\n"
                + "        {\n"
                + "            \"a\": 1.2, \"b\": 4.5, \"c\": 1.8,\n"
                + "            \"d\": 3.5, \"e\": 1.2, \"f\": 2.4\n"
                + "        }\n"
                + "    ],\n"
                + "    \"gamma_correction\":true,\n"
                + "    \"gamma\": 2.0,\n"
                + "    \"symmetry_level\": 1\n"
                + "}\n";

        writeJsonToTempDir(jsonContent, "test.json");

        AppConfig expected = TestsUtil.createAppConfig(
                1920,
                1080,
                5,
                2500,
                1,
                Path.of("result.png"),
                true,
                2.0,
                1,
                List.of(Map.of("a", 1.2, "b", 4.5, "c", 1.8, "d", 3.5, "e", 1.2, "f", 2.4)),
                Map.of("spherical", 1.5));

        JsonConfigParser parser = new JsonConfigParser(jsonContent, new JsonConfigToAppConfigParser());
        AppConfig actual = parser.parse();

        assertEquals(actual, expected);
    }

    @Test
    void parse_giveValidJsonConfigWithSeveralNonLinearFunction_returnAppConfig() throws IOException {
        String jsonContent = "{\n" + "    \"size\": {\n"
                + "        \"width\": 1920,\n"
                + "        \"height\": 1080\n"
                + "    },\n"
                + "    \"iteration_count\": 2500,\n"
                + "    \"output_path\": \"result.png\",\n"
                + "    \"threads\": 1,\n"
                + "    \"seed\": 5,\n"
                + "    \"functions\": [\n"
                + "        {\n"
                + "            \"name\": \"spherical\",\n"
                + "            \"weight\": 1.5\n"
                + "        },\n"
                + "        {\n"
                + "            \"name\": \"popcorn\",\n"
                + "            \"weight\": 1.5\n"
                + "        }\n"
                + "    ],\n"
                + "    \"affine_params\": [\n"
                + "        {\n"
                + "            \"a\": 1.2, \"b\": 4.5, \"c\": 1.8,\n"
                + "            \"d\": 3.5, \"e\": 1.2, \"f\": 2.4\n"
                + "        }\n"
                + "    ],\n"
                + "    \"gamma_correction\":true,\n"
                + "    \"gamma\": 2.0,\n"
                + "    \"symmetry_level\": 1\n"
                + "}\n";

        writeJsonToTempDir(jsonContent, "test.json");

        JsonConfigParser parser = new JsonConfigParser(jsonContent, new JsonConfigToAppConfigParser());
        AppConfig actual = parser.parse();

        assertEquals(1920, actual.width());
        assertEquals(1080, actual.height());
        assertEquals(2500, actual.iterationsCount());
        assertEquals(1, actual.countOfThreads());
        assertEquals(Path.of("result.png"), actual.outputPath());
        assertEquals(5, actual.seed());
        assertTrue(actual.isGammaCorrectionEnabled());
        assertEquals(2.0, actual.valueOfGamma(), 0.0001);
        assertEquals(1, actual.symmetryLevel());

        assertEquals(1, actual.affineFunctions().size());

        assertEquals(2, actual.nonLinearFunctions().size());

        long sphericalCount = actual.nonLinearFunctions().stream()
                .filter(f -> f.getClass().getSimpleName().toLowerCase().contains("spherical"))
                .count();
        long popcornCount = actual.nonLinearFunctions().stream()
                .filter(f -> f.getClass().getSimpleName().toLowerCase().contains("popcorn"))
                .count();

        assertEquals(1, sphericalCount);
        assertEquals(1, popcornCount);
    }

    @Test
    void parse_giveValidJsonConfigWithSeveralAffineFunctions_returnAppConfig() throws IOException {
        String jsonContent = "{\n" + "    \"size\": {\n"
                + "        \"width\": 1920,\n"
                + "        \"height\": 1080\n"
                + "    },\n"
                + "    \"iteration_count\": 2500,\n"
                + "    \"output_path\": \"result.png\",\n"
                + "    \"threads\": 1,\n"
                + "    \"seed\": 5,\n"
                + "    \"functions\": [\n"
                + "        {\n"
                + "            \"name\": \"spherical\",\n"
                + "            \"weight\": 1.5\n"
                + "        }\n"
                + "    ],\n"
                + "    \"affine_params\": [\n"
                + "        {\n"
                + "            \"a\": 1.2, \"b\": 4.5, \"c\": 1.8,\n"
                + "            \"d\": 3.5, \"e\": 1.2, \"f\": 2.4\n"
                + "        },\n"
                + "        {\n"
                + "            \"a\": 2.2, \"b\": 2.5, \"c\": 0.8,\n"
                + "            \"d\": 3.5, \"e\": 1.2, \"f\": 2.4\n"
                + "        }\n"
                + "    ],\n"
                + "    \"gamma_correction\":true,\n"
                + "    \"gamma\": 2.0,\n"
                + "    \"symmetry_level\": 1\n"
                + "}\n";

        writeJsonToTempDir(jsonContent, "test.json");

        AppConfig expected = TestsUtil.createAppConfig(
                1920,
                1080,
                5,
                2500,
                1,
                Path.of("result.png"),
                true,
                2.0,
                1,
                List.of(
                        Map.of("a", 1.2, "b", 4.5, "c", 1.8, "d", 3.5, "e", 1.2, "f", 2.4),
                        Map.of("a", 2.2, "b", 2.5, "c", 0.8, "d", 3.5, "e", 1.2, "f", 2.4)),
                Map.of("spherical", 1.5));

        JsonConfigParser parser = new JsonConfigParser(jsonContent, new JsonConfigToAppConfigParser());
        AppConfig actual = parser.parse();

        assertEquals(actual, expected);
    }

    @Test
    void parse_giveInvalidJsonConfig_throwException() throws IOException {
        String jsonContent = "{\n" + "    \"size\": {\n"
                + "        \"width\": 1920,\n"
                + "        \"height\": 1080\n"
                + "    },\n"
                + "    \"iteration_count\": 2500,\n"
                + "    \"output_path\": \"result.png\",\n"
                + "    \"threads\": 1,\n"
                + "    \"seed\": 5,\n"
                + "    \"functions\": [\n"
                + "        {\n"
                + "            \"name\": \"hearts\",\n"
                + "            \"weight\": 1.5\n"
                + "        }\n"
                + "    ],\n"
                + "    \"affine_params\": [\n"
                + "        {\n"
                + "            \"a\": 1.2, \"b\": 4.5, \"c\": 1.8,\n"
                + "            \"d\": 3.5, \"e\": 1.2, \"f\": 2.4\n"
                + "        }\n"
                + "    ],\n"
                + "    \"gamma_correction\":true,\n"
                + "    \"gamma\": 2.0,\n"
                + "    \"symmetry_level\": 1\n"
                + "}\n";

        writeJsonToTempDir(jsonContent, "test.json");

        AppConfig expected = TestsUtil.createAppConfig(
                1920,
                1080,
                5,
                2500,
                1,
                Path.of("result.png"),
                true,
                2.0,
                1,
                List.of(Map.of("a", 1.2, "b", 4.5, "c", 1.8, "d", 3.5, "e", 1.2, "f", 2.4)),
                Map.of("spherical", 1.5));

        JsonConfigParser parser = new JsonConfigParser(jsonContent, new JsonConfigToAppConfigParser());
        assertThrows(IllegalArgumentException.class, parser::parse);
    }
}
