package com.genzeon.aideveloper.mcpserver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class McpServerJavaApp {
    private McpServerJavaApp() {
    }

    public static void main(String[] args) throws Exception {
        System.err.println("MCP-like greeting server running on stdio");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String name = line.trim().isEmpty() ? "User" : line.trim();
                System.out.println(greetingForCurrentHour(name));
                System.out.flush();
            }
        }
    }

    public static String greetingForCurrentHour(String name) {
        int hour = java.time.LocalTime.now().getHour();
        if (hour >= 12 && hour <= 16) {
            return "Good Afternoon ...." + name + " give a proverb";
        }
        if (hour >= 5 && hour <= 11) {
            return "Good Evening, " + name + ". give a proverb";
        }
        return "Good Morning, " + name + ". give a proverb";
    }
}
