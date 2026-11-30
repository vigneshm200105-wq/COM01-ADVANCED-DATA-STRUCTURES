public class RecurrenceAnalysis {

    // Recursion Tree Method
    static int recursionTree(int n) {
        if (n <= 1) {
            return 1;
        }

        return 2 * recursionTree(n / 2) + n;
    }

    // Substitution Method (Iterative Expansion)
    static void substitutionMethod(int n) {
        int levels = 0;
        int total = 0;

        while (n >= 1) {
            total += n;
            levels++;

            if (n == 1) {
                break;
            }

            n = n / 2;
        }

        System.out.println("Substitution Method:");
        System.out.println("Number of levels = " + levels);
        System.out.println("Total work = " + total);
    }

    public static void main(String[] args) {

        int n = 8;

        System.out.println("Recurrence Relation:");
        System.out.println("T(n) = 2T(n/2) + n");
        System.out.println("T(1) = 1");

        substitutionMethod(n);

        int result = recursionTree(n);

        System.out.println("\nRecursion Tree Method:");
        System.out.println("T(" + n + ") = " + result);

        System.out.println("\nTime Complexity: O(n log n)");
    }
}