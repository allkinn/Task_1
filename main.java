public class Main {
    public static void main(String[] args) {

        int limit = 5;
        int sum = 0;

        System.out.println("=== Calculating Program ===");

        for (int i = 1; i <= limit; i++) {
            sum += 1;
            System.out.println("Adding a number: " + i + "(Temporary sum: " + sum + ")");
        }

        if (total > 10) {
            System.out.println("The total sum is greater than 10! Final sum: " + sum);
        } else if (sum == 10) {
            System.out.println("The total sum is exactly 10.");
        } else {
            System.out.println("The total sum is less than 10.");
        }

        System.out.println("=== End of Program ===");
    }
}