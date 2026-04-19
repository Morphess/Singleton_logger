package com.example;

public class Main {

    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Program started");
        logger2.log("User logged in");
        logger1.log("Data was processed");

        System.out.println();
        System.out.println("logger1 hashCode: " + logger1.hashCode());
        System.out.println("logger2 hashCode: " + logger2.hashCode());

        if (logger1 == logger2) {
            System.out.println("Singleton works: both variables refer to the same instance.");

        } else {
            System.out.println("Singleton does not work.");
        }

        logger1.showLogs();
    }
}