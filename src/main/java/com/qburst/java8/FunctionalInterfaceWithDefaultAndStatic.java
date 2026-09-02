package com.qburst.java8;

@FunctionalInterface
interface FunctionalInterfaceWithDefaultAndStatic {
    int AddNumber(int n1, int n2);

    default boolean sampleAddition() {
        System.out.println("Adding 1 and 3 from interface default= " + (1+3));
        return false;
    }

    static void printSample() {
        System.out.println("Hello! This is sample printing from Interface static method...");
    }
}
