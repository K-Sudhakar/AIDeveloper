package com.genzeon.aideveloper.ml;

public final class Models {
    private Models() {
    }

    public record InsuranceData(double age, double highBp, double lowBp, double premium) {
        public InsuranceData(double age, double premium) {
            this(age, 0, 0, premium);
        }
    }

    public record FruitData(double weight, String color, boolean apple, String fruitType) {
    }

    public record CustomerData(double age, double spending) {
    }

    public record RagLookup(String description, String questionsToAsk, double[] descriptionEmbedding) {
    }
}
