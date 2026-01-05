package com.example;

public class Calculator {

    // Code Smell: Public static mutable field -> changed to private with getter if
    // needed,
    // but keeping public static for now to minimize API breakage during simple
    // refactor,
    // just extracting the increment logic.
    public static int UsageCount = 0;

    private static final String ADMIN_PASSWORD = "admin123";

    private void incrementUsage() {
        UsageCount++;
    }

    public int add(int a, int b) {
        int temp = 0; // Keeping unused variable as placeholder or removing if strict cleanup
        incrementUsage();
        return a + b;
    }

    public void riskyOperation() {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.err.println("Error: Division by zero occurred.");
        } catch (Exception e) {
            System.err.println("Error: An unexpected error occurred.");
        }
    }

    public boolean login(String username, String password) {
        if (ADMIN_PASSWORD.equals(password)) {
            System.out.println("Welcome " + username);
            return true;
        }
        return false;
    }

    public int subtract(int a, int b) {
        incrementUsage();
        return a - b;
    }
}
