//AI use: ChatGPT used for algorithm concept explanations and code compilation error fixes.

package generator;

import java.util.List;
import quadratic.QuadraticEquationSolver;
import dateconverter.DateFormatConverter;

public class Main {

    public static void main(String[] args) {

        CombinatorialGenerator generator = new CombinatorialGenerator();

        List<List<String>> quadraticParams = List.of(
                List.of("-1", "0", "1"), // a
                List.of("-2", "0", "2"), // b
                List.of("-1", "0", "1") // c
        );

        List<List<String>> quadraticTests = generator.allCombinations(quadraticParams);
        QuadraticEquationSolver solver = new QuadraticEquationSolver();

        for (List<String> combination : quadraticTests) {
            try {
                double a = Double.parseDouble(combination.get(0));
                double b = Double.parseDouble(combination.get(1));
                double c = Double.parseDouble(combination.get(2));
                QuadraticEquationSolver.Complex[] roots = solver.solve(a, b, c);
                System.out.println(
                        "For a=" + a + ", b=" + b + ", c=" + c + " => Roots: " + java.util.Arrays.toString(roots));
            } catch (IllegalArgumentException e) {
                System.out.println("For combination " + combination + " => " + e.getMessage());
            }
        }

        List<List<String>> dateParams = List.of(
                List.of("2024", "2023", "abcd"),
                List.of("02", "04", "13"),
                List.of("29", "30", "31"),
                List.of("-", "/"));

        List<List<String>> dateTests = generator.allCombinations(dateParams);
        DateFormatConverter converter = new DateFormatConverter();
        for (List<String> combination : dateTests) {
            String year = combination.get(0);
            String month = combination.get(1);
            String day = combination.get(2);
            String sep = combination.get(3);
            String dateStr = year + sep + month + sep + day;
            try {
                String converted = converter.convert(dateStr);
                System.out.println("Converted date: " + converted);
            } catch (IllegalArgumentException e) {
                System.out.println("Error converting date '" + dateStr + "': " + e.getMessage());
            }

        }

        // ECC
        List<List<String>> quadraticTests1 = generator.eachChoice(quadraticParams);
        System.out.println("\n--- Quad ECC ---");

        for (List<String> combination : quadraticTests1) {
            System.out.println(combination);
        }
        List<List<String>> dateTests1 = generator.eachChoice(dateParams);
        System.out.println("\n--- Date ECC ---");
        for (List<String> combination : dateTests1) {
            System.out.println(combination);
        }

        // PWC
        List<List<String>> quadraticTests2 = generator.pairwise(quadraticParams);
        System.out.println("\n--- Quad PWC ---");

        for (List<String> combination : quadraticTests2) {
            System.out.println(combination);
        }

        List<List<String>> dateTests2 = generator.pairwise(dateParams);
        System.out.println("\n--- Date PWC ---");

        for (List<String> combination : dateTests2) {
            System.out.println(combination);
        }

        // BCC
        List<List<String>> quadraticTests3 = generator.baseChoice(quadraticParams, List.of("1", "2", "-1"));
        System.out.println("\n--- Quad BCC ---");
        for (List<String> combination : quadraticTests3) {
            System.out.println(combination);
        }
        List<List<String>> dateTests3 = generator.baseChoice(dateParams, List.of("2023", "04", "30", "-"));
        System.out.println("\n--- Date BCC ---");
        for (List<String> combination : dateTests3) {
            System.out.println(combination);
        }
        // tWise
        List<List<String>> quadraticTests4 = generator.tWise(quadraticParams, 3);
        System.out.println("\n--- Quad tWise ---");
        for (List<String> combination : quadraticTests4) {
            System.out.println(combination);
        }

        List<List<String>> dateTWise2 = generator.tWise(dateParams, 2);
        List<List<String>> dateTWise3 = generator.tWise(dateParams, 3);
        List<List<String>> dateTWise4 = generator.tWise(dateParams, 4);
        System.out.println("\n--- Date tWise ---");
        System.out.println("ACoC: " + dateTests.size());
        System.out.println("t=2 (PWC): " + dateTWise2.size());
        System.out.println("t=3 (3-way): " + dateTWise3.size());
        System.out.println("t=4 (4-way): " + dateTWise4.size());

        }
    }
