package generator;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

public class CategoryPartitionGenerator {

    public static class Choice {

        // Fields
        private final String name;
        private final Set<String> properties;
        private final Set<String> requiredProperties;
        private final boolean isError;
        private final boolean isSingle;

        // Constructor
        public Choice(String name, Set<String> properties, Set<String> requiredProperties,
                boolean isError, boolean isSingle) {
            this.name = name;
            this.properties = new HashSet<>(properties);
            this.requiredProperties = new HashSet<>(requiredProperties);
            this.isError = isError;
            this.isSingle = isSingle;
        }

        // Getters
        public String getName() {
            return name;
        }

        public Set<String> getProperties() {
            return properties;
        }

        public Set<String> getRequiredProperties() {
            return requiredProperties;
        }

        public boolean isError() {
            return isError;
        }

        public boolean isSingle() {
            return isSingle;
        }
    }

    public static class Category {

        // Fields
        private final String name;
        private final List<Choice> choices;

        // Constructor
        public Category(String name, List<Choice> choices) {
            this.name = name;
            this.choices = new ArrayList<>(choices);
        }

        // Getters
        public String getName() {
            return name;
        }

        public List<Choice> getChoices() {
            return choices;
        }
    }

    public static class TestFrame {

        // Fields
        private final List<Choice> selectedChoices;

        // Constructor
        public TestFrame(List<Choice> selectedChoices) {
            this.selectedChoices = new ArrayList<>(selectedChoices);
        }

        // Getters
        public List<Choice> getSelectedChoices() {
            return selectedChoices;
        }
    }

    // ACoC with Category Partitioning (Error and Single Choice Handling)
    private boolean satisfiesConstraints(Choice choice, Set<String> activeProperties) {
        return activeProperties.containsAll(choice.getRequiredProperties());
    }

    public List<TestFrame> generateFrames(List<Category> categories) {
        List<TestFrame> finalFrames = new ArrayList<>();
        List<List<Choice>> combinations = new ArrayList<>();
        combinations.add(new ArrayList<>());

        Set<Choice> emittedSpecialChoices = new HashSet<>();

        for (Category category : categories) {
            List<List<Choice>> nextCombinations = new ArrayList<>();

            for (List<Choice> current : combinations) {
                Set<String> activeProperties = collectProperties(current);
                boolean matchedAny = false;

                for (Choice choice : category.getChoices()) {
                    if (satisfiesConstraints(choice, activeProperties)) {
                        matchedAny = true;

                        if (choice.isError() || choice.isSingle()) {
                            if (emittedSpecialChoices.add(choice)) {
                                List<Choice> extended = new ArrayList<>(current);
                                extended.add(choice);
                                finalFrames.add(new TestFrame(extended));
                            }
                        } else {
                            List<Choice> extended = new ArrayList<>(current);
                            extended.add(choice);
                            nextCombinations.add(extended);
                        }
                    }
                }

                if (!matchedAny) {
                    nextCombinations.add(current);
                }
            }

            combinations = nextCombinations;
        }

        for (List<Choice> combo : combinations) {
            finalFrames.add(new TestFrame(combo));
        }

        return finalFrames;
    }

    private Set<String> collectProperties(List<Choice> choices) {
        Set<String> props = new HashSet<>();
        for (Choice c : choices) {
            props.addAll(c.getProperties());
        }
        return props;
    }
}