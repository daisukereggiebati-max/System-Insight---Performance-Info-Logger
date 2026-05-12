public class SystemInsight {

    public static void main(String[] args) {

        try {

            // Welcome message
            System.out.println("Welcome to System Insight!");

            // Retrieve system properties
            String javaVersion = System.getProperty("java.version");
            String osName = System.getProperty("os.name");
            String osVersion = System.getProperty("os.version");
            String userDir = System.getProperty("user.dir");

            // Start timing
            long startTime = System.nanoTime();

            // Perform calculation
            double sum = 0;

            for (int i = 1; i <= 1000000; i++) {
                sum += Math.sqrt(i);
            }

            // End timing
            long endTime = System.nanoTime();

            // Calculate elapsed time
            long elapsedNano = endTime - startTime;
            double elapsedMilli = elapsedNano / 1_000_000.0;

            // Display results
            System.out.println("\n===== SYSTEM INFORMATION =====");
            System.out.println("Java Version: " + javaVersion);
            System.out.println("OS Name: " + osName);
            System.out.println("OS Version: " + osVersion);
            System.out.println("Working Directory: " + userDir);

            System.out.println("\n===== PERFORMANCE RESULT =====");
            System.out.println("Sum of square roots: " + sum);
            System.out.println("Elapsed Time: " + elapsedMilli + " milliseconds");

        } catch (Exception e) {

            // Display errors
            System.err.println("An error occurred: " + e.getMessage());

        }
    }
}