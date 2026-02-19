import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;

public class TaskSchedulerGUI extends JFrame {

    private JTextField titleField, deadlineField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityBox;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private TaskManager manager;

    public TaskSchedulerGUI() {
        super("Task Scheduler App");
        manager = new TaskManager();

        // Set up main frame
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));

        // Set application icon
        try {
            ImageIcon icon = new ImageIcon("data/task_icon.png");
            setIconImage(icon.getImage());
        } catch (Exception e) {
            System.out.println("Icon not found, using default");
        }

        // Create a header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JLabel headerLabel = new JLabel("Task Scheduler");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Main content panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));

        // Input Panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(15, 15, 15, 15)));
        inputPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Title field
        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setForeground(Color.BLACK);
        inputPanel.add(titleLabel, gbc);
        gbc.gridx++;
        titleField = new JTextField(20);
        titleField.setForeground(Color.BLACK);
        titleField.setBackground(Color.WHITE);
        titleField.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        inputPanel.add(titleField, gbc);

        // Description area
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel descLabel = new JLabel("Description:");
        descLabel.setForeground(Color.BLACK);
        inputPanel.add(descLabel, gbc);
        gbc.gridx++;
        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setForeground(Color.BLACK);
        descriptionArea.setBackground(Color.WHITE);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        inputPanel.add(descriptionScroll, gbc);

        // Deadline field
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel deadlineLabel = new JLabel("Deadline (dd-mm-yyyy):");
        deadlineLabel.setForeground(Color.BLACK);
        inputPanel.add(deadlineLabel, gbc);
        gbc.gridx++;
        deadlineField = new JTextField(20);
        deadlineField.setForeground(Color.BLACK);
        deadlineField.setBackground(Color.WHITE);
        deadlineField.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        inputPanel.add(deadlineField, gbc);

        // Priority combo box
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel priorityLabel = new JLabel("Priority:");
        priorityLabel.setForeground(Color.BLACK);
        inputPanel.add(priorityLabel, gbc);
        gbc.gridx++;
        priorityBox = new JComboBox<>(new String[]{"High", "Medium", "Low"});
        priorityBox.setForeground(Color.BLACK);
        priorityBox.setBackground(Color.WHITE);
        priorityBox.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));
        inputPanel.add(priorityBox, gbc);

        // Button panel
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setOpaque(false);

        JButton addButton = createStyledButton("Add Task", new Color(46, 204, 113));
        addButton.setForeground(Color.BLACK);
        JButton deleteButton = createStyledButton("Delete Selected", new Color(231, 76, 60));
        deleteButton.setForeground(Color.BLACK);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        inputPanel.add(buttonPanel, gbc);

        mainPanel.add(inputPanel, BorderLayout.NORTH);

        // Task List Panel
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder("Your Tasks"),
                new EmptyBorder(10, 10, 10, 10)));
        listPanel.setBackground(Color.WHITE);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setForeground(Color.BLACK);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setCellRenderer(new TaskListRenderer());
        taskList.setFixedCellHeight(40);
        taskList.setBorder(new EmptyBorder(5, 5, 5, 5));

        JScrollPane listScroll = new JScrollPane(taskList);
        listScroll.setBorder(new LineBorder(new Color(200, 200, 200)));
        listPanel.add(listScroll, BorderLayout.CENTER);

        mainPanel.add(listPanel, BorderLayout.CENTER);

        // Bottom Panel - Load/Save
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottomPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        bottomPanel.setBackground(new Color(240, 240, 240));

        JButton saveButton = createStyledButton("Save Tasks", new Color(52, 152, 219));
        saveButton.setForeground(Color.BLACK);
        JButton loadButton = createStyledButton("Load Tasks", new Color(155, 89, 182));
        loadButton.setForeground(Color.BLACK);

        bottomPanel.add(loadButton);
        bottomPanel.add(saveButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // === Action Listeners ===
        addButton.addActionListener(e -> {
            String title = titleField.getText();
            String desc = descriptionArea.getText();
            String deadline = deadlineField.getText();
            int priority = priorityBox.getSelectedIndex() + 1;

            if (title.isEmpty() || deadline.isEmpty()) {
                showErrorDialog("Title and Deadline are required!");
                return;
            }

            Task task = new Task(title, desc, deadline, priority);
            manager.addTask(task);
            updateTaskList();
            clearInputs();
            showSuccessDialog("Task added successfully!");
        });

        deleteButton.addActionListener(e -> {
            String selected = taskList.getSelectedValue();
            if (selected != null) {
                String title = selected.split("\\|")[0].trim();
                boolean removed = manager.removeTask(title);
                if (removed) {
                    updateTaskList();
                    showSuccessDialog("Task deleted successfully.");
                } else {
                    showErrorDialog("Task not found.");
                }
            } else {
                showErrorDialog("No task selected.");
            }
        });

        saveButton.addActionListener(e -> {
            manager.saveToFile("data/tasks.txt");
            showSuccessDialog("Tasks saved to file.");
        });

        loadButton.addActionListener(e -> {
            manager.loadFromFile("data/tasks.txt");
            updateTaskList();
            showSuccessDialog("Tasks loaded from file.");
        });

        // Center the window on screen
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Custom list cell renderer class
    private class TaskListRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            String text = value.toString();
            if (text.contains("High")) {
                setBackground(isSelected ? new Color(255, 200, 200) : new Color(255, 230, 230));
            } else if (text.contains("Medium")) {
                setBackground(isSelected ? new Color(255, 235, 200) : new Color(255, 245, 230));
            } else {
                setBackground(isSelected ? new Color(200, 255, 200) : new Color(230, 255, 230));
            }

            setBorder(new CompoundBorder(
                    new MatteBorder(0, 0, 1, 0, new Color(220, 220, 220)),
                    new EmptyBorder(5, 10, 5, 10)));

            return this;
        }
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
                new LineBorder(bgColor.darker()),
                new EmptyBorder(5, 15, 5, 15)));
        button.setFont(new Font("SansSerif", Font.BOLD, 12));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showSuccessDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateTaskList() {
        listModel.clear();
        manager.sortTasksByPriority();
        LinkedList<Task> tasks = manager.getTasks();
        for (Task t : tasks) {
            listModel.addElement(t.getTitle() + " | " + t.getDeadline() + " | " + priorityLabel(t.getPriority()));
        }
    }

    private String priorityLabel(int p) {
        return switch (p) {
            case 1 -> "High";
            case 2 -> "Medium";
            case 3 -> "Low";
            default -> "Unknown";
        };
    }

    private void clearInputs() {
        titleField.setText("");
        descriptionArea.setText("");
        deadlineField.setText("");
        priorityBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new TaskSchedulerGUI();
        });
    }
}