package me.medev.strings;

/**
 * Examples of String and StringBuilder manipulation
 */
public class StringManipulation {
    public static void demonstrateStrings() {
        // String methods
        String text = "Hello, Java 17!";
        System.out.println("Original: " + text);
        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Substring: " + text.substring(0, 5));
        System.out.println("Contains 'Java': " + text.contains("Java"));

        // StringBuilder for mutable strings
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); // Append
        sb.insert(5, ","); // Insert
        sb.replace(7, 12, "Java"); // Replace
        sb.reverse(); // Reverse
        System.out.println("StringBuilder manipulations: " + sb);
        sb.reverse(); // Reverse back

        // Text Block (Java 15+)
        String json = """
                {
                    "name": "Java",
                    "version": "17",
                    "features": [
                        "Text Blocks",
                        "Pattern Matching",
                        "Records"
                    ]
                }""";
        System.out.println("\nText Block Example:\n" + json);

        // String concatenation vs StringBuilder
        long startTime = System.currentTimeMillis();
        String result = "";
        for (int i = 0; i < 1000; i++) {
            result += "a"; // Inefficient
        }
        long stringTime = System.currentTimeMillis() - startTime;

        startTime = System.currentTimeMillis();
        StringBuilder efficientResult = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            efficientResult.append("a"); // More efficient
        }
        long stringBuilderTime = System.currentTimeMillis() - startTime;

        System.out.println("\nPerformance Comparison:");
        System.out.println("String concatenation time: " + stringTime + "ms");
        System.out.println("StringBuilder time: " + stringBuilderTime + "ms");
    }
}
