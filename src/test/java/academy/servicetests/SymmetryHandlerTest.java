package academy.servicetests;

import static org.junit.jupiter.api.Assertions.*;

import academy.fractalgenerator.utils.SymmetryHandler;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class SymmetryHandlerTest {

    @Test
    void calculateSymmetricalPoints_giveZeroLevelSymmetry_returnSameCoordinates() {
        double x = 2.324;
        double y = 1.213;

        SymmetryHandler handler = new SymmetryHandler(0);
        List<double[]> coordinates = handler.calculateSymmetricalPoints(x, y);

        assertEquals(1, coordinates.size());

        double[] actual = coordinates.getFirst();

        assertEquals(x, actual[0]);
        assertEquals(y, actual[1]);
    }

    @Test
    void calculateSymmetricalPoints_giveFistLevelSymmetry_returnSameCoordinates() {
        double x = 2.324;
        double y = 1.213;

        SymmetryHandler handler = new SymmetryHandler(1);
        List<double[]> coordinates = handler.calculateSymmetricalPoints(x, y);

        assertEquals(1, coordinates.size());

        double[] actual = coordinates.getFirst();

        assertEquals(x, actual[0]);
        assertEquals(y, actual[1]);
    }

    @Test
    void calculateSymmetricalPoints_giveSecondLevelSymmetry_returnTwoSymmetricalPoints() {
        double x = 2;
        double y = 1;

        double expectedX = -2;
        double expectedY = -1;

        SymmetryHandler handler = new SymmetryHandler(2);
        List<double[]> coordinates = handler.calculateSymmetricalPoints(x, y);

        assertEquals(2, coordinates.size());

        double[] actual = coordinates.get(1);

        assertEquals(expectedX, actual[0], 0.00001);
        assertEquals(expectedY, actual[1], 0.00001);
    }

    @Test
    void calculateSymmetricalPoints_giveFourthLevelSymmetry_returnTwoSymmetricalPoints() {
        double x = 2;
        double y = 1;

        List<double[]> expectedPoints = new ArrayList<>(
                List.of(new double[] {2, 1}, new double[] {-1, 2}, new double[] {-2, -1}, new double[] {1, -2}));

        SymmetryHandler handler = new SymmetryHandler(4);
        List<double[]> actualPoints = handler.calculateSymmetricalPoints(x, y);

        assertEquals(4, actualPoints.size());

        for (int i = 0; i < actualPoints.size(); i++) {
            double[] actual = actualPoints.get(i);
            double[] expected = expectedPoints.get(i);

            assertEquals(2, actual.length);
            for (int j = 0; j < actual.length; j++) {
                assertEquals(actual[j], expected[j], 0.00001);
            }
        }
    }
}
