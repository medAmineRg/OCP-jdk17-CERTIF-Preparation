package me.medev.primitives;

/**
 * Examples of primitives, wrappers, and Math API usage
 */
public class PrimitivesAndWrappers {
    public static void demonstrateTypes() {
        // Primitive types
        byte byteValue = 127;
        short shortValue = 32767;
        int intValue = 2147483647;
        long longValue = 9223372036854775807L;
        float floatValue = 3.14f;
        double doubleValue = 3.14159265359;
        boolean booleanValue = true;
        char charValue = 'A';

        // Wrapper classes
        Byte wrappedByte = Byte.valueOf(byteValue);
        Short wrappedShort = Short.valueOf(shortValue);
        Integer wrappedInt = Integer.valueOf(intValue);
        Long wrappedLong = Long.valueOf(longValue);
        Float wrappedFloat = Float.valueOf(floatValue);
        Double wrappedDouble = Double.valueOf(doubleValue);
        Boolean wrappedBoolean = Boolean.valueOf(booleanValue);
        Character wrappedChar = Character.valueOf(charValue);

        // Math API examples
        System.out.println("Math API Examples:");
        System.out.println("π (PI) = " + Math.PI);
        System.out.println("e = " + Math.E);
        System.out.println("Square root of 16 = " + Math.sqrt(16));
        System.out.println("2^3 = " + Math.pow(2, 3));
        System.out.println("Random number = " + Math.random());

        // Type promotion and casting
        int a = 5;
        double b = 2.0;
        double result = a / b; // int is promoted to double
        System.out.println("5/2.0 = " + result);

        // Explicit casting
        double pi = Math.PI;
        int roundedPi = (int) pi; // Explicit casting, decimal part is truncated
        System.out.println("PI cast to int = " + roundedPi);
    }
}
