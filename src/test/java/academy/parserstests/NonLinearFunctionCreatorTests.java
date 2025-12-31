package academy.parserstests;

import static org.junit.jupiter.api.Assertions.*;

import academy.TestsUtil;
import academy.configservice.parsers.cliconfig.NonLinearFunctionCreator;
import academy.configservice.parsers.cliconfig.NonLinearFunctionParser;
import academy.functions.nonlinearfunctions.AbstractFunction;
import org.junit.jupiter.api.Test;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class NonLinearFunctionCreatorTests {

    @Test
    void createNonLinearFunctionList_giveValidFunctions_returnListOfNonLinearFunctions() {
        String functions = "sinusoidal:1.0,spherical:2.0";
        List<AbstractFunction> expected = TestsUtil.createNonLinearFunction(Map.of(
            "sinusoidal", 1.0,
            "spherical", 2.0
        ));

        NonLinearFunctionCreator creator = new NonLinearFunctionCreator(new NonLinearFunctionParser());
        List<AbstractFunction> actual = creator.createNonLinearFunctionList(functions);

        actual.sort(Comparator.comparing(f -> f.getClass().getSimpleName()));
        expected.sort(Comparator.comparing(f -> f.getClass().getSimpleName()));

        assertEquals(actual, expected);
    }

    @Test
    void createNonLinearFunctionList_giveNonExistFunctions_throwException() {
        String functions = "sinusoidal:1.0,heart:2.0";

        NonLinearFunctionCreator creator = new NonLinearFunctionCreator(new NonLinearFunctionParser());
        assertThrows(IllegalArgumentException.class, () -> creator.createNonLinearFunctionList(functions));
    }

    @Test
    void createNonLinearFunctionList_giveInvalidFunction_throwException() {
        String functions = "sinusoidal/1.0,heart:2.0";

        NonLinearFunctionCreator creator = new NonLinearFunctionCreator(new NonLinearFunctionParser());
        assertThrows(IllegalArgumentException.class, () -> creator.createNonLinearFunctionList(functions));
    }
}
