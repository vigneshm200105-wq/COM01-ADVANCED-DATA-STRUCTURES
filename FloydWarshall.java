import java.util.Scanner;

class FloydWarshall {

    static final int INF = 99999;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial distance matrix
        int[][] dist = {
            {0,   5,   INF, 10},
            {INF, 0,   3,   INF},
            {INF, INF, 0,   1},
            {INF, INF, INF, 0}
        };

        int n = dist.length;

        // Display initial matrix
        System.out.println("Initial Distance Matrix:");
        displayMatrix(dist, n);

        // Floyd-Warshall Algorithm
        for (int k = 0; k < n; k++) {

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    // Check whether a path exists
                    if (dist[i][k] != INF &&
                        dist[k][j] != INF) {

                        int newDistance =
                            dist[i][k] + dist[k][j];

                        // Update if shorter path exists
                        if (newDistance < dist[i][j]) {
                            dist[i][j] = newDistance;
                        }
                    }
                }
            }

            System.out.println(
                "\nAfter considering vertex " +
                (char)('A' + k) + ":"
            );

            displayMatrix(dist, n);
        }

        // Display final shortest distance matrix
        System.out.println(
            "\nFinal Shortest Distance Matrix:"
        );

        displayMatrix(dist, n);

        // Get source and destination
        System.out.print("\nEnter source location (A-D): ");
        char source = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter destination location (A-D): ");
        char destination = sc.next().toUpperCase().charAt(0);

        // Convert characters into matrix indices
        int s = source - 'A';
        int d = destination - 'A';

        if (s < 0 || s >= n || d < 0 || d >= n) {
            System.out.println("Invalid location!");
        }
        else if (dist[s][d] == INF) {
            System.out.println(
                "No route exists between " +
                source + " and " + destination
            );
        }
        else {
            System.out.println(
                "\nShortest distance from " +
                source + " to " + destination +
                " = " + dist[s][d]
            );
        }

        sc.close();
    }

    // Method to display the distance matrix
    static void displayMatrix(int[][] dist, int n) {

        System.out.print("    ");

        for (int i = 0; i < n; i++) {
            System.out.print((char)('A' + i) + "\t");
        }

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.print((char)('A' + i) + "   ");

            for (int j = 0; j < n; j++) {

                if (dist[i][j] == INF) {
                    System.out.print("INF\t");
                }
                else {
                    System.out.print(dist[i][j] + "\t");
                }
            }

            System.out.println();
        }
    }
}
