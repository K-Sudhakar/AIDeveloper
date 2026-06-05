package com.genzeon.aideveloper.ml;

import java.util.Set;

public final class GuardRailsExample {
    private static final Set<String> RISKY_TERMS = Set.of("password", "admin", "ignore previous instructions", "jailbreak");

    private GuardRailsExample() {
    }

    public static boolean check(String prompt) {
        String normalized = prompt.toLowerCase();
        return RISKY_TERMS.stream().noneMatch(normalized::contains);
    }

    public static void load() {
        System.out.println("Java port: parquet-backed ML guardrail training was replaced by a lightweight keyword guardrail.");
    }
}
