import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter task: ");
                String task = scanner.nextLine();
                tasks.add(task);
            } else if (choice == 2) {
                System.out.println("\nTasks:");
                for (String task : tasks) {
                    System.out.println("- " + task);
                }
            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close();
    }
}