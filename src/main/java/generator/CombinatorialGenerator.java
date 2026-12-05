// AI Use: ChatGPT used for concept explanations and compilation error fixes.

package generator;

import java.util.List;
import java.util.ArrayList;


public class CombinatorialGenerator {
    //ACoC 
    public List<List<String>> allCombinations(List<List<String>> parameters) {

        List<List<String>> combinations = new ArrayList<>();

        if (parameters == null || parameters.isEmpty()) {
            return combinations;
        }

        combinations.add(new ArrayList<>());
        for (List<String> paramValues : parameters) {
            if (paramValues == null || paramValues.isEmpty()) {
                return combinations;
            }
            List<List<String>> newCombinations = new ArrayList<>();
            for (List<String> existing : combinations) {
                for (String value : paramValues) {
                    List<String> updated = new ArrayList<>(existing);
                    updated.add(value);
                    newCombinations.add(updated);
                }
             
            }
            combinations = newCombinations;
        }


        return combinations;
    }
    // ECC
    public List<List<String>> eachChoice(List<List<String>> parameters) {

        List<List<String>> combinations = new ArrayList<>();

        int maxSize = 0;
        
        if (parameters == null || parameters.isEmpty()) {
                return combinations;
        }
        for (List<String> paramValues : parameters) {
            if (paramValues == null || paramValues.isEmpty()) {
                return combinations;
            }
            maxSize = Math.max(maxSize, paramValues.size());
        }
        for (int i = 0; i < maxSize; i++) {
            List<String> combination = new ArrayList<>();
            for (List<String> param : parameters) {
                if (!param.isEmpty()) {
                    combination.add(param.get(i % param.size()));
                }
            }
            combinations.add(combination);
        }

        return combinations;
    }
}