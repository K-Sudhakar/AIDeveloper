package com.genzeon.aideveloper.ml;

public final class MachineLearningClassApp {
    public static final String DATA_PATH = System.getenv().getOrDefault("AIDEV_DATA_PATH", "MachinelearningClass/Data/");

    private MachineLearningClassApp() {
    }

    public static void main(String[] args) {
        String lab = args.length == 0 ? "lab11" : args[0].toLowerCase();
        switch (lab) {
            case "lab1" -> AllLabs.lab1SimplestMlCode();
            case "lab2" -> AllLabs.lab2ModelIsMathFormula();
            case "lab3" -> AllLabs.lab3WithMultiFeature();
            case "lab4" -> AllLabs.lab4UsingTestData();
            case "lab5" -> AllLabs.lab5CheckingRsAndRmse();
            case "lab9" -> AllLabs.lab9LogisticClassification();
            case "lab10" -> AllLabs.lab10MulticlassClassification();
            case "lab11" -> AllLabs.lab11SimpleClustering();
            case "lab12" -> AllLabs.lab12OneHotEncoding();
            case "lab13" -> AllLabs.lab13Bow();
            case "lab14" -> AllLabs.lab14TfIdf();
            case "lab15" -> AllLabs.lab15Embedding();
            default -> {
                System.out.println("Unknown lab: " + lab);
                System.out.println("Available: lab1, lab2, lab3, lab4, lab5, lab9, lab10, lab11, lab12, lab13, lab14, lab15");
            }
        }
    }
}
