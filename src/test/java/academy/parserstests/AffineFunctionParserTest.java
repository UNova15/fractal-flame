package academy.parserstests;

import static org.junit.jupiter.api.Assertions.*;

import academy.TestsUtil;
import academy.configservice.parsers.cliconfig.AffineFunctionParser;
import academy.functions.AffineFunction;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;

public class AffineFunctionParserTest {

    @Test
    void parseFunction_giveValidAffineFunction_returnListOfAffineFunction() {
        String affineFunction = "0.6,0.1,-0.2,-0.1,0.6,-0.1";
        List<AffineFunction> expected = TestsUtil.createAffineFunctions(List.of(
            Map.of("a", 0.6, "b", 0.1, "c", -0.2, "d", -0.1, "e", 0.6, "f", -0.1))
        );

        AffineFunctionParser parser = new AffineFunctionParser();
        List<AffineFunction> actual = parser.parseFunction(affineFunction);

        assertEquals(actual, expected);
    }

    @Test
    void parseFunction_giveSeveralValidAffineFunction_returnListOfAffineFunction() {
        String affineFunction = "0.6,0.1,-0.2,-0.1,0.6,-0.1/0.6,-0.1,0.2,0.1,0.6,-0.1";
        List<AffineFunction> expected = TestsUtil.createAffineFunctions(List.of(
            Map.of("a", 0.6, "b", 0.1, "c", -0.2, "d", -0.1, "e", 0.6, "f", -0.1),
            Map.of("a", 0.6, "b", -0.1, "c", 0.2, "d", 0.1, "e", 0.6, "f", -0.1)
        ));

        AffineFunctionParser parser = new AffineFunctionParser();
        List<AffineFunction> actual = parser.parseFunction(affineFunction);

        assertEquals(actual, expected);
    }

    @Test
    void parseFunction_giveInvalidAffineFunction_throwException() {
        String affineFunction = "0.6,0.1,-0.2,-0.1,0.6,-0.1:0.6,-0.1,0.2,0.1,0.6,-0.1";

        AffineFunctionParser parser = new AffineFunctionParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseFunction(affineFunction));
    }

    @Test
    void parseFunction_giveInvalidAffineString_throwException() {
        String affineFunction = "a 0.1, b 0.3";

        AffineFunctionParser parser = new AffineFunctionParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseFunction(affineFunction));
    }

    @Test
    void parseFunction_giveInsufficientNumberOfArguments_throwException() {
        String affineFunction = "0.6,0.1,-0.2,-0.1,0.6";

        AffineFunctionParser parser = new AffineFunctionParser();
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> parser.parseFunction(affineFunction));
    }
}
