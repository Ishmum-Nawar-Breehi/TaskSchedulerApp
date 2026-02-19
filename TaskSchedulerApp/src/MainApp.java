import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        String filename = "data/tasks.txt";

        boolean running = true;
        while (running) {
            System.out.println("\n=== Task Scheduler Menu ===");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View All Tasks");
            System.out.println("4. Save Tasks to File");
            System.out.println("5. Load Tasks from File");
            System.out.println("6. Sort Tasks by Priority");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine();

                    System.out.print("Enter deadline (dd-mm-yyyy): ");
                    String deadline = scanner.nextLine();

                    System.out.print("Enter priority (1 = High, 2 = Medium, 3 = Low): ");
                    int priority = Integer.parseInt(scanner.nextLine());

                    Task newTask = new Task(title, desc, deadline, priority);
                    manager.addTask(newTask);
                    System.out.println("Task added.");
                    break;

                case "2":
                    System.out.print("Enter task title to remove: ");
                    String removeTitle = scanner.nextLine();
                    boolean removed = manager.removeTask(removeTitle);
                    if (removed) {
                        System.out.println("Task removed.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case "3":
                    manager.displayTasks();
                    break;

                case "4":
                    manager.saveToFile(filename);
                    break;

                case "5":
                    manager.loadFromFile(filename);
                    break;

                case "6":
                    manager.sortTasksByPriority();
                    System.out.println("Tasks sorted by priority.");
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
        System.out.println("Exiting Task Scheduler.");
    }
}

