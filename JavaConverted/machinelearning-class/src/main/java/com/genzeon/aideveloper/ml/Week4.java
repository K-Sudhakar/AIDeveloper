package com.genzeon.aideveloper.ml;

public final class Week4 {
    private Week4() {
    }

    public static void lab15SimpleBertEncoding(String inputText) {
        double[] target = SimpleMl.hashingEmbedding("I love cricket and especially batting.", 64);
        double[] input = SimpleMl.hashingEmbedding(inputText, 64);
        System.out.println(Common.cosineSimilarity(target, input));
    }

    public static void lab16FailedGptEncoding() {
        System.out.println("Java port: ONNX GPT inference requires adding ONNX Runtime Java and the GPT model file.");
    }

    public static void lab17SimpleChatGptOnline() {
        System.out.println("Java port: use generic-ai-client for OpenAI HTTP chat calls.");
    }

    public static void lab18RagChatGptOnline(String candidateDescription) {
        String question = AllLabs.semanticSearch(candidateDescription);
        System.out.println("Prompt: Ask only: " + question + ". Display at least 10 questions");
    }

    public static void lab19PromptUnderstanding() {
        System.out.println("Java port: use generic-ai-client for conversational OpenAI HTTP calls.");
    }
}
