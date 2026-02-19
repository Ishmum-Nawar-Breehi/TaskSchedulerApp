public class Task {
    private String title;
    private String description;
    private String deadline;
    private int priority; // 1 = High, 2 = Medium, 3 = Low

    public Task(String title, String description, String deadline, int priority) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getDeadline() {
        return deadline;
    }

    public int getPriority() {
        return priority;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    // To show task nicely
    @Override
    public String toString() {
        String priorityLabel;
        switch (priority) {
            case 1: priorityLabel = "High"; break;
            case 2: priorityLabel = "Medium"; break;
            case 3: priorityLabel = "Low"; break;
            default: priorityLabel = "Unknown";
        }
        return "Title: " + title + "\n" +
                "Description: " + description + "\n" +
                "Deadline: " + deadline + "\n" +
                "Priority: " + priorityLabel;
    }

    // Convert to CSV format for file storage
    public String toCSV() {
        return title + "," + description + "," + deadline + "," + priority;
    }

    // Convert from CSV to Task
    public static Task fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", -1);
        if (parts.length < 4) return null;
        return new Task(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]));
    }
}

