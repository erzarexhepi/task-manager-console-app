package taskmanager;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/** The console menu. It reads input and calls Task and TaskStorage. */
public class Main {

    public static void main(String[] args) throws IOException {
        TaskStorage storage = new TaskStorage(Path.of("tasks.txt"));
        List<Task> tasks = storage.load();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n=== Task Manager ===");
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Complete task");
            System.out.println("4. Delete task");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            switch (scanner.nextLine().trim()) {
                case "1" -> addTask(scanner, tasks);
                case "2" -> listTasks(tasks);
                case "3" -> completeTask(scanner, tasks);
                case "4" -> deleteTask(scanner, tasks);
                case "5" -> running = false;
                default -> System.out.println("Unknown choice.");
            }
            storage.save(tasks); // save after every action
        }
        System.out.println("Goodbye.");
    }

    private static void addTask(Scanner scanner, List<Task> tasks) {
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Due date (YYYY-MM-DD): ");
        try {
            LocalDate due = LocalDate.parse(scanner.nextLine().trim());
            tasks.add(new Task(title, due));
            System.out.println("Task added.");
        } catch (DateTimeParseException e) {
            System.out.println("Wrong date format. Task not added.");
        }
    }

    private static void listTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private static void completeTask(Scanner scanner, List<Task> tasks) {
        int index = askForNumber(scanner, tasks);
        if (index >= 0) {
            tasks.get(index).complete();
            System.out.println("Task completed.");
        }
    }

    private static void deleteTask(Scanner scanner, List<Task> tasks) {
        int index = askForNumber(scanner, tasks);
        if (index >= 0) {
            tasks.remove(index);
            System.out.println("Task deleted.");
        }
    }

    /** Asks for a task number. Returns the list index, or -1 if the number is not valid. */
    private static int askForNumber(Scanner scanner, List<Task> tasks) {
        listTasks(tasks);
        System.out.print("Task number: ");
        try {
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (index >= 0 && index < tasks.size()) {
                return index;
            }
        } catch (NumberFormatException e) {
            // fall through to the error message
        }
        System.out.println("Invalid number.");
        return -1;
    }
}
