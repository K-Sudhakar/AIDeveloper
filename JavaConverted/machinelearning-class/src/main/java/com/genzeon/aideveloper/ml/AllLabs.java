package com.genzeon.aideveloper.ml;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.genzeon.aideveloper.ml.Models.CustomerData;
import com.genzeon.aideveloper.ml.Models.FruitData;
import com.genzeon.aideveloper.ml.Models.RagLookup;

public final class AllLabs {
    private AllLabs() {
    }

    public static void lab1SimplestMlCode() {
        var model = SimpleMl.linearRegression(DataRegression.getLinearInsuranceData());
        System.out.println(model.predict(82));
    }

    public static void lab2ModelIsMathFormula() {
        var model = SimpleMl.linearRegression(DataRegression.getLinearInsuranceData());
        System.out.println("--- Model Parameters ---");
        System.out.println("Intercept (Bias): " + model.intercept());
        System.out.println("Slope (Weight):   " + model.weights()[0]);
        System.out.println("Equation: y = " + model.weights()[0] + "x + " + model.intercept());
    }

    public static void lab3WithMultiFeature() {
        var model = SimpleMl.multiFeatureGradientRegression(DataRegression.getLinearInsuranceDataMultiFeature());
        System.out.println(model.predict(82, 145, 92));
    }

    public static void lab4UsingTestData() {
        var model = SimpleMl.linearRegression(DataRegression.getLinearInsuranceData());
        DataRegression.getTestData().forEach(row -> System.out.println(model.predict(row.age())));
    }

    public static void lab5CheckingRsAndRmse() {
        var model = SimpleMl.linearRegression(DataRegression.getLinearInsuranceData());
        System.out.println("R-Squared: " + SimpleMl.rSquared(DataRegression.getTestData(), model));
        System.out.println("RMSE: " + SimpleMl.rmse(DataRegression.getTestData(), model));
    }

    public static void lab9LogisticClassification() {
        System.out.println(SimpleMl.isAppleByWeight(12));
    }

    public static void lab10MulticlassClassification() {
        var result = SimpleMl.classifyFruit(new FruitData(110, "Yellow", false, ""), DataRegression.getFruitData());
        System.out.println("Predicted Type: " + result);
    }

    public static void lab11SimpleClustering() {
        int cluster = SimpleMl.kMeansCustomerCluster(new CustomerData(55, 35000), DataRegression.getCustomerData(), 3);
        System.out.println("Cluster: " + cluster);
    }

    public static void lab12OneHotEncoding() {
        Map<String, double[]> encoded = SimpleMl.oneHot(List.of("Mango", "Apple", "Berry"));
        System.out.println("One-Hot Encoded Vectors:");
        encoded.forEach((fruit, vector) -> System.out.println(fruit + " " + Arrays.toString(vector)));
    }

    public static void lab13Bow() {
        List<String> samples = List.of("This camera camera is good", "This camera is bad");
        List<String> vocabulary = SimpleMl.vocabulary(samples);
        System.out.println("1st: " + Arrays.toString(SimpleMl.bagOfWords(samples.get(0), vocabulary)));
        System.out.println("2nd: " + Arrays.toString(SimpleMl.bagOfWords("My Name is Shiv", vocabulary)));
    }

    public static void lab14TfIdf() {
        List<String> samples = List.of("This camera camera is good", "This camera is bad");
        List<String> vocabulary = SimpleMl.vocabulary(samples);
        samples.forEach(sample -> System.out.println("TF-IDF Vector: " + Arrays.toString(SimpleMl.tfIdf(sample, samples, vocabulary))));
    }

    public static void lab15Embedding() {
        double[] king = SimpleMl.hashingEmbedding("king", 32);
        double[] queen = SimpleMl.hashingEmbedding("queen", 32);
        double[] camera = SimpleMl.hashingEmbedding("camera", 32);
        System.out.printf("Distance (King vs. Queen): %.4f%n", Common.cosineSimilarity(king, queen));
        System.out.printf("Distance (King vs. Camera): %.4f%n", Common.cosineSimilarity(king, camera));
    }

    public static String semanticSearch(String candidateDescription) {
        double[] candidate = SimpleMl.hashingEmbedding(candidateDescription, 64);
        RagLookup best = DataRegression.getRagData().stream()
                .max((left, right) -> Double.compare(
                        Common.cosineSimilarity(SimpleMl.hashingEmbedding(left.description(), 64), candidate),
                        Common.cosineSimilarity(SimpleMl.hashingEmbedding(right.description(), 64), candidate)))
                .orElseThrow();
        System.out.println(best.description() + " ask him " + best.questionsToAsk());
        return best.questionsToAsk();
    }
}
