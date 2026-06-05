package com.genzeon.aideveloper.mcpclient;

import com.genzeon.aideveloper.mcpserver.McpServerJavaApp;

import java.util.Scanner;

public final class McpClientJavaApp {
    private McpClientJavaApp() {
    }

    public static void main(String[] args) {
        System.out.println("Available MCP Tools:");
        System.out.println("- GoodMorning");
        System.out.println("- GoodEvening");
        System.out.println("- GoodAfternoon");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Enter name");
            String name = scanner.nextLine();
            System.out.println("AI Response:");
            System.out.println(McpServerJavaApp.greetingForCurrentHour(name));
        }
    }
}
