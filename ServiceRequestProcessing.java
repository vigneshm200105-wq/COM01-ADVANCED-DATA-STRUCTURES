import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ServiceRequestProcessing {

    public static void main(String[] args) {

        Queue<String> requests = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Service Request Processing ---");
            System.out.println("1. Add Service Request");
            System.out.println("2. Process Service Request");
            System.out.println("3. Display Pending Requests");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Service Request: ");
                    String request = sc.nextLine();

                    requests.add(request);
                    System.out.println("Request Added Successfully!");
                    break;

                case 2:
                    if (requests.isEmpty()) {
                        System.out.println("No Pending Requests!");
                    } else {
                        String processed = requests.poll();
                        System.out.println("Processing Request: " + processed);
                    }
                    break;

                case 3:
                    if (requests.isEmpty()) {
                        System.out.println("No Pending Requests!");
                    } else {
                        System.out.println("Pending Service Requests:");
                        for (String r : requests) {
                            System.out.println(r);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}