import java.io.*;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Comparator;

public class TaskManager {
    private LinkedList<Task> tasks;

    public TaskManager() {
        tasks = new LinkedList<>();
    }

    // Add a task to the list
    public void addTask(Task task) {
        tasks.add(task);
    }

    // Remove a task by title
    public boolean removeTask(String title) {
        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                tasks.remove(t);
                return true;
            }
        }
        return false;
    }

    // Display all tasks
    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task.toString());
            System.out.println("--------------------");
        }
    }

    // Sort tasks by priority (1 = High, so lower is higher)
    public void sortTasksByPriority() {
        Collections.sort(tasks, Comparator.comparingInt(Task::getPriority));
    }

    // Save tasks to text file
    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Task task : tasks) {
                writer.write(task.toCSV());
                writer.newLine();
            }
            System.out.println("Tasks saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load tasks from text file
    public void loadFromFile(String filename) {
        tasks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = Task.fromCSV(line);
                if (task != null) {
                    tasks.add(task);
                }
            }
            System.out.println("Tasks loaded from file.");
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    // Getter (useful for GUI display)
    public LinkedList<Task> getTasks() {
        return tasks;
    }
}

