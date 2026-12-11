//AI use: ChatGPT used for algorithm concept explanations and code compilation error fixes.

package generator;

import java.util.ArrayList;
import java.util.List;
import quadratic.QuadraticEquationSolver;
import dateconverter.DateFormatConverter;

import generator.CategoryPartitionGenerator.Category;
import generator.CategoryPartitionGenerator.Choice;
import generator.CategoryPartitionGenerator.TestFrame;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Combinatoral Testing
        CombinatorialGenerator generator = new CombinatorialGenerator();

        List<List<String>> quadraticParams = List.of(
                List.of("-2", "0", "2"), // a negative, zero (linear), positive
                List.of("-4", "0", "4"), // b negative, zero, positive
                List.of("-3", "0", "2") // c negative, zero, positive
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
                List.of("2023", "2024","1900", "2000", "abcd"), // not divisible by 4, divisible by 4, divisible by 100 not 400, divisible by 400, not a number
                List.of("00", "01", "02", "04","12", "13"), // // off-point, on-point (31 day), February, 30 day, on-point, off-point
                List.of("00", "01", "28", "29", "30", "31", "32"), // off-point, on-point, Feb non-leap end, leap day, 30-day end, 31-day end, off-point
                List.of("-", "/")); // valid, invalid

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
        List<List<String>> quadraticTests3 = generator.baseChoice(quadraticParams, List.of("2", "4", "-3"));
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

        // Category Partition Testing
        CategoryPartitionGenerator cpGenerator = new CategoryPartitionGenerator();
        // Quadratic Category-Partition Testing
        List<Category> quadraticCategories = List.of(
                new Category("Coefficient a", List.of(
                        new Choice("a == 0", Set.of("aZero"), Set.of(), false, false),
                        new Choice("a > 0", Set.of("aNonZero"), Set.of(), false, false),
                        new Choice("a < 0", Set.of("aNonZero"), Set.of(), false, false))),
                new Category("Coefficient b", List.of(
                        new Choice("b == 0", Set.of("bZero"), Set.of("aZero"), false, false),
                        new Choice("b != 0", Set.of("bNonZero"), Set.of("aZero"), false, false))),
                new Category("Coefficient c", List.of(
                        new Choice("c == 0", Set.of(), Set.of("aZero", "bZero"), true, false),
                        new Choice("c != 0", Set.of(), Set.of("aZero", "bZero"), false, true),
                        new Choice("c == 0", Set.of(), Set.of("aZero", "bNonZero"), false, false),
                        new Choice("c != 0", Set.of(), Set.of("aZero", "bNonZero"), false, false))),
                new Category("Discriminant", List.of(
                        new Choice("Delta > 0", Set.of(), Set.of("aNonZero"), false, false),
                        new Choice("Delta == 0", Set.of(), Set.of("aNonZero"), false, false),
                        new Choice("Delta < 0", Set.of(), Set.of("aNonZero"), false, false))));

        List<TestFrame> quadraticFrames = cpGenerator.generateFrames(quadraticCategories);
        System.out.println("Quadratic Test Frames (" + quadraticFrames.size() + "):");

        int frameNum = 1;
        for (TestFrame frame : quadraticFrames) {
            List<String> choiceNames = new ArrayList<>();
            for (Choice c : frame.getSelectedChoices()) {
                choiceNames.add(c.getName());
            }
            System.out.println("TF" + frameNum + ": " + choiceNames);
            frameNum++;
        }

        // Date Category-Partition Testing
        // Date Category-Partition Testing
        List<Category> dateCategories = List.of(
                new Category("Input Format", List.of(
                        new Choice("null", Set.of(), Set.of(), true, false),
                        new Choice("Empty string", Set.of(), Set.of(), true, false),
                        new Choice("Invalid format", Set.of(), Set.of(), true, false),
                        new Choice("Valid format (YYYY-MM-DD)", Set.of("ValidFormat"), Set.of(), false, false))),
                new Category("Month Type", List.of(
                        new Choice("Invalid month (< 01 or > 12)", Set.of(), Set.of("ValidFormat"), true, false),
                        new Choice("31-day month", Set.of("Month31"), Set.of("ValidFormat"), false, false),
                        new Choice("30-day month", Set.of("Month30"), Set.of("ValidFormat"), false, false),
                        new Choice("February", Set.of("Feb"), Set.of("ValidFormat"), false, false))),
                new Category("Year Type", List.of(
                        new Choice("Leap year", Set.of("LeapYear"), Set.of("Feb"), false, false),
                        new Choice("Non-leap year", Set.of("NonLeapYear"), Set.of("Feb"), false, false))),
                new Category("Day Value", List.of(
                        new Choice("Day < 01", Set.of(), Set.of("ValidFormat"), true, false),
                        new Choice("01 <= Day <= 28", Set.of(), Set.of("ValidFormat"), false, false),
                        new Choice("Day == 29", Set.of(), Set.of("ValidFormat"), false, false),
                        new Choice("Day == 30", Set.of(), Set.of("ValidFormat"), false, false),
                        new Choice("Day == 31", Set.of(), Set.of("ValidFormat"), false, false),
                        new Choice("Day > 31", Set.of(), Set.of("ValidFormat"), true, false))));

        List<TestFrame> dateFrames = cpGenerator.generateFrames(dateCategories);

        System.out.println("\nDate Test Frames (" + dateFrames.size() + "):");

        frameNum = 1;
        for (TestFrame frame : dateFrames) {
            List<String> choiceNames = new ArrayList<>();
            for (Choice c : frame.getSelectedChoices()) {
                choiceNames.add(c.getName());
            }
            System.out.println("TF" + frameNum + ": " + choiceNames);
            frameNum++;
        }
    }

}
