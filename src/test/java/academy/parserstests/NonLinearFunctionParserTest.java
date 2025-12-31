package academy.parserstests;

import static org.junit.jupiter.api.Assertions.*;

import academy.configservice.parsers.cliconfig.NonLinearFunctionParser;
import academy.dto.NonLinearFunctionTypes;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class NonLinearFunctionParserTest {

    @Test
    void parseFunction_giveValidNonLinearFunction_returnMapOfFunctionTypesAndWeights() {
        String function = "swirl:1.0";
        Map<NonLinearFunctionTypes, Double> expected = Map.of(NonLinearFunctionTypes.SWIRL, 1.0);

        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        Map<NonLinearFunctionTypes, Double> actual = parser.parseFunction(function);

        assertEquals(actual, expected);
    }

    @Test
    void parseFunction_giveValidNonLinearFunctions_returnMapOfFunctionTypesAndWeights() {
        String function = "swirl:1.0,popcorn:2.0,linear:0.55";
        Map<NonLinearFunctionTypes, Double> expected = Map.of(
                NonLinearFunctionTypes.SWIRL,
                1.0,
                NonLinearFunctionTypes.POPCORN,
                2.0,
                NonLinearFunctionTypes.LINEAR,
                0.55);

        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        Map<NonLinearFunctionTypes, Double> actual = parser.parseFunction(function);

        assertEquals(actual, expected);
    }

    @Test
    void parseFunction_giveNonExistNonLinearFunction_throwException() {
        String function = "hearts:3.0";

        NonLinearFunctionParser parser = new NonLinearFunctionParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseFunction(function));
    }
}
