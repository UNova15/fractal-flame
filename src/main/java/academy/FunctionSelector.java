package academy;

import academy.functions.NonLinearFunction;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class FunctionSelector {
    private final Random randomGenerator;

    public FunctionSelector(long seed){
        this.randomGenerator = new Random(seed);
    }

    /*public void normalizationProbabilitiesNonLinearFunctions(List<NonLinearFunction> functions) {
        double sumProbabilities = functions.stream().mapToDouble(NonLinearFunctionType::getWeight).sum();

        for (NonLinearFunction function : functions) {
            double probability = function.getWeight() / sumProbabilities;
            function.setProbability(probability);
        }
    }*/

    //Выбор случайной нелинейной функции из общего списка функций
    public NonLinearFunction selectNonLinearFunction(Map<NonLinearFunction,Double> functions) {
        double probability = randomGenerator.nextDouble();

        double sumOfProbabilities = 0;

        for (NonLinearFunction function : functions.keySet()) {
            sumOfProbabilities += functions.get(function);

            if (probability <= sumOfProbabilities) {
                return function;
            }
        }

        //TODO пофиксить
        throw new IllegalArgumentException();
    }


    public FractalFunction selectFractalFunction(List<FractalFunction> functions) {
        int index = randomGenerator.nextInt(functions.size());
        return functions.get(index);
    }
}
