package com.qburst;

public class PrimitiveDataTypes {

    public static void main(String[] args) {
        System.out.println("Data types and examples:-");

        // Size: 1 byte (8 bits), Range: –128 to 127, It is a signed integer type.
        // When to use: When you want to save memory, Used in large arrays or file streams.
        byte by = 13;
        System.out.println(by);

        // Size: 2 bytes (16 bits), Range: –32,768 to 32,767, Signed integer type.
        // When to use: Memory optimization when int is too large and values are small.
        short sh = 25000;
        System.out.println(sh);

        // Size: 2 bytes (16 bits), Range: 0 to 65,535 (Unicode values), Used to store single character.
        // When to use: Storing characters, symbols, Unicode values, international text.
        char ch = 'A';
        System.out.println(ch);

        // Size: 4 bytes (32 bits), Range: Approx ±3.4 × 10^38, Precision: 6–7 decimal digits, Must use f or F suffix.
        // When to use: Scientific calculations, When memory matters and precision is not critical.
        float fl = 2.4F;
        System.out.println(fl);

        // Size: 8 bytes (64 bits), Range: Approx ±1.7 × 10^308, Precision: 15–16 decimal digits, Default floating-point type.
        // When to use: Financial calculations, High precision calculations.
        double db = 34.2;
        System.out.println(db);

        // Size: 4 bytes (32 bits), Range: –2,147,483,648 to 2,147,483,647, Default integer type in Java.
        // Most commonly used for: Counting, Loop variables, IDs
        int no = 12312312;
        System.out.println(no);

        // Size: 8 bytes (64 bits), Range: –9,223,372,036,854,775,808 to 9,223,372,036,854,775,807.
        // When to use: Large numbers like population, financial systems, timestamps, big IDs.
        long lg = 9876543210L; // L suffix required
        System.out.println(lg);

        // Size: JVM dependent (not precisely defined), Range: true or false, Logical type.
        // When to use: Conditions, flags, decision-making, authentication checks.
        boolean isActive = true;
        System.out.println(isActive);
    }
}
