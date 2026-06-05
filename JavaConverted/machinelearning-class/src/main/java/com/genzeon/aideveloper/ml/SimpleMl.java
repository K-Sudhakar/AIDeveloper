package com.genzeon.aideveloper.ml;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import com.genzeon.aideveloper.ml.Models.CustomerData;
import com.genzeon.aideveloper.ml.Models.FruitData;
import com.genzeon.aideveloper.ml.Models.InsuranceData;

public final class SimpleMl {
    private SimpleMl() {
    }

    public record LinearModel(double intercept, double[] weights) {
        public double predict(double... features) {
            double value = intercept;
            for (int i = 0; i < weights.length; i++) {
                value += weights[i] * features[i];
            }
            return value;
        }
    }

    public static LinearModel linearRegression(List<InsuranceData> rows) {
        double meanX = rows.stream().mapToDouble(InsuranceData::age).average().orElse(0);
        double meanY = rows.stream().mapToDouble(InsuranceData::premium).average().orElse(0);
        double numerator = 0;
        double denominator = 0;
        for (InsuranceData row : rows) {
            numerator += (row.age() - meanX) * (row.premium() - meanY);
            denominator += Math.pow(row.age() - meanX, 2);
        }
        double slope = numerator / denominator;
        double intercept = meanY - slope * meanX;
        return new LinearModel(intercept, new double[] { slope });
    }

    public static LinearModel multiFeatureGradientRegression(List<InsuranceData> rows) {
        double intercept = 0;
        double[] weights = new double[] { 0, 0, 0 };
        double learningRate = 0.00000001;
        for (int epoch = 0; epoch < 80_000; epoch++) {
            double interceptGradient = 0;
            double[] gradient = new double[weights.length];
            for (InsuranceData row : rows) {
                double[] x = { row.age(), row.highBp(), row.lowBp() };
                double error = intercept + dot(weights, x) - row.premium();
                interceptGradient += error;
                for (int i = 0; i < weights.length; i++) {
                    gradient[i] += error * x[i];
                }
            }
            intercept -= learningRate * interceptGradient / rows.size();
            for (int i = 0; i < weights.length; i++) {
                weights[i] -= learningRate * gradient[i] / rows.size();
            }
        }
        return new LinearModel(intercept, weights);
    }

    public static double rSquared(List<InsuranceData> rows, LinearModel model) {
        double mean = rows.stream().mapToDouble(InsuranceData::premium).average().orElse(0);
        double ssResidual = 0;
        double ssTotal = 0;
        for (InsuranceData row : rows) {
            double prediction = model.predict(row.age());
            ssResidual += Math.pow(row.premium() - prediction, 2);
            ssTotal += Math.pow(row.premium() - mean, 2);
        }
        return 1 - ssResidual / ssTotal;
    }

    public static double rmse(List<InsuranceData> rows, LinearModel model) {
        double mse = rows.stream()
                .mapToDouble(row -> Math.pow(row.premium() - model.predict(row.age()), 2))
                .average()
                .orElse(0);
        return Math.sqrt(mse);
    }

    public static boolean isAppleByWeight(double weight) {
        return weight >= 100 && weight <= 170;
    }

    public static String classifyFruit(FruitData input, List<FruitData> training) {
        return training.stream()
                .min(Comparator.comparingDouble(row -> fruitDistance(input, row)))
                .map(FruitData::fruitType)
                .orElse("Unknown");
    }

    public static int kMeansCustomerCluster(CustomerData input, List<CustomerData> customers, int k) {
        List<double[]> centroids = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            CustomerData seed = customers.get(i);
            centroids.add(new double[] { seed.age(), seed.spending() / 1000.0 });
        }
        Map<Integer, List<CustomerData>> assignments = new LinkedHashMap<>();
        for (int iteration = 0; iteration < 20; iteration++) {
            assignments.clear();
            for (int i = 0; i < k; i++) {
                assignments.put(i, new ArrayList<>());
            }
            for (CustomerData customer : customers) {
                assignments.get(nearestCentroid(new double[] { customer.age(), customer.spending() / 1000.0 }, centroids)).add(customer);
            }
            for (int i = 0; i < k; i++) {
                List<CustomerData> cluster = assignments.get(i);
                if (!cluster.isEmpty()) {
                    centroids.set(i, new double[] {
                            cluster.stream().mapToDouble(CustomerData::age).average().orElse(0),
                            cluster.stream().mapToDouble(CustomerData::spending).average().orElse(0) / 1000.0 });
                }
            }
        }
        return nearestCentroid(new double[] { input.age(), input.spending() / 1000.0 }, centroids) + 1;
    }

    public static Map<String, double[]> oneHot(List<String> values) {
        List<String> vocabulary = new ArrayList<>(new TreeSet<>(values));
        Map<String, double[]> result = new LinkedHashMap<>();
        for (String value : values) {
            double[] vector = new double[vocabulary.size()];
            vector[vocabulary.indexOf(value)] = 1;
            result.put(value, vector);
        }
        return result;
    }

    public static List<String> vocabulary(List<String> texts) {
        return texts.stream()
                .flatMap(text -> tokenize(text).stream())
                .distinct()
                .sorted()
                .toList();
    }

    public static double[] bagOfWords(String text, List<String> vocabulary) {
        Map<String, Long> counts = tokenize(text).stream().collect(Collectors.groupingBy(word -> word, Collectors.counting()));
        double[] vector = new double[vocabulary.size()];
        for (int i = 0; i < vocabulary.size(); i++) {
            vector[i] = counts.getOrDefault(vocabulary.get(i), 0L);
        }
        return vector;
    }

    public static double[] tfIdf(String text, List<String> corpus, List<String> vocabulary) {
        Set<String> documentWords = Set.copyOf(tokenize(text));
        double[] tf = bagOfWords(text, vocabulary);
        double[] vector = new double[vocabulary.size()];
        for (int i = 0; i < vocabulary.size(); i++) {
            String word = vocabulary.get(i);
            long documentsContainingWord = corpus.stream().filter(doc -> tokenize(doc).contains(word)).count();
            double idf = Math.log((1.0 + corpus.size()) / (1.0 + documentsContainingWord)) + 1.0;
            vector[i] = documentWords.contains(word) ? tf[i] * idf : 0;
        }
        return vector;
    }

    public static double[] hashingEmbedding(String text, int dimensions) {
        double[] vector = new double[dimensions];
        for (String token : tokenize(text)) {
            int bucket = Math.floorMod(token.hashCode(), dimensions);
            vector[bucket] += 1.0;
        }
        return vector;
    }

    private static List<String> tokenize(String text) {
        return List.of(text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 ]", " ").trim().split("\\s+"))
                .stream()
                .filter(word -> !word.isBlank())
                .toList();
    }

    private static int nearestCentroid(double[] vector, List<double[]> centroids) {
        int nearest = 0;
        double bestDistance = Double.MAX_VALUE;
        for (int i = 0; i < centroids.size(); i++) {
            double distance = Common.euclideanDistance(vector, centroids.get(i));
            if (distance < bestDistance) {
                bestDistance = distance;
                nearest = i;
            }
        }
        return nearest;
    }

    private static double fruitDistance(FruitData left, FruitData right) {
        double colorPenalty = left.color().equalsIgnoreCase(right.color()) ? 0 : 80;
        return Math.abs(left.weight() - right.weight()) + colorPenalty;
    }

    private static double dot(double[] left, double[] right) {
        double value = 0;
        for (int i = 0; i < left.length; i++) {
            value += left[i] * right[i];
        }
        return value;
    }
}
