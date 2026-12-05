// AI Use: ChatGPT used for concept explanations and compilation error fixes.

package generator;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;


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
    // PWC
    public List<List<String>> pairwise(List<List<String>> parameters) {

        List<List<String>> combinations = new ArrayList<>();
        if (parameters == null || parameters.isEmpty()) {
            return combinations;
        }

        List<List<String>> candidates = allCombinations(parameters);
        if (candidates.isEmpty()) {
            return combinations;
        }
        if (parameters.size() == 1) {
            return candidates;
        }

        Set<String> uncoveredPairs = new HashSet<>();
        int numParams = parameters.size();
        for (int i = 0; i < numParams; i++) {
            for (int j = i + 1; j < numParams; j++) {
                for (String val1 : parameters.get(i)) {
                    for (String val2 : parameters.get(j)) {
                        uncoveredPairs.add(i + ":" + val1 + "|" + j + ":" + val2);
                    }
                }
            }
        }
        
        while (!uncoveredPairs.isEmpty()) {
            List<String> bestCandidate = null;
            int maxCovered = -1;

            for (List<String> candidate : candidates) {
                int coveredCount = 0;
                for (int i = 0; i < numParams; i++) {
                    for (int j = i + 1; j < numParams; j++) {
                        String pair = i + ":" + candidate.get(i) + "|" + j + ":" + candidate.get(j);
                        if (uncoveredPairs.contains(pair)) {
                            coveredCount++;
                        }
                    }
                }
            
                if (coveredCount > maxCovered) {
                    maxCovered = coveredCount;
                    bestCandidate = candidate;
                }
            }
        

            if (bestCandidate == null || maxCovered <= 0) {
                break;
            }

            combinations.add(bestCandidate);

            for (int i = 0; i < numParams; i++) {
                for (int j = i + 1; j < numParams; j++) {
                    String pair = i + ":" + bestCandidate.get(i) + "|" + j + ":" + bestCandidate.get(j);
                    uncoveredPairs.remove(pair);
                }
            }
        }
        return combinations;
    }
    // BCC
    public List<List<String>> baseChoice(List<List<String>> parameters, List<String> baseValues) {
        
        List<List<String>> combinations = new ArrayList<>();
        if (parameters == null || parameters.isEmpty() || baseValues == null || baseValues.size() != parameters.size()) {
            return combinations;
        }

        for(List<String> paramValues : parameters) {
            if (paramValues == null || paramValues.isEmpty()) {
                return combinations;
            }
        }
        combinations.add(new ArrayList<>(baseValues));

        for (int i = 0; i < parameters.size(); i++) {
            String baseValue = baseValues.get(i);
            List<String> paramValues = parameters.get(i);
            for (String value : paramValues) {
                if (!value.equals(baseValue)) {
                    List<String> variation = new ArrayList<>(baseValues);
                    variation.set(i, value);
                    combinations.add(variation);
                }
            }
        }

        return combinations;
    }
}