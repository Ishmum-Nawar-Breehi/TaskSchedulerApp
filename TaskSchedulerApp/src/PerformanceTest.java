public class PerformanceTest {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        // ---------- Add 100 tasks ----------
        long startAdd100 = System.nanoTime();
        for (int i = 1; i <= 100; i++) {
            Task t = new Task("Task" + i, "Auto-generated task", "31-12-2025", i % 3 + 1);
            manager.addTask(t);
        }
        long endAdd100 = System.nanoTime();
        System.out.println("Time to add 100 tasks: " + (endAdd100 - startAdd100) / 1_000_000.0 + " ms");

        // ---------- Remove 100 tasks ----------
        long startRemove100 = System.nanoTime();
        for (int i = 1; i <= 100; i++) {
            manager.removeTask("Task" + i);
        }
        long endRemove100 = System.nanoTime();
        System.out.println("Time to remove 100 tasks: " + (endRemove100 - startRemove100) / 1_000_000.0 + " ms");

        // ---------- Add 150 tasks ----------
        long startAdd150 = System.nanoTime();
        for (int i = 1; i <= 150; i++) {
            Task t = new Task("Task" + i, "Auto-generated task", "31-12-2025", i % 3 + 1);
            manager.addTask(t);
        }
        long endAdd150 = System.nanoTime();
        System.out.println("Time to add 150 tasks: " + (endAdd150 - startAdd150) / 1_000_000.0 + " ms");

        // ---------- Remove 150 tasks ----------
        long startRemove150 = System.nanoTime();
        for (int i = 1; i <= 150; i++) {
            manager.removeTask("Task" + i);
        }
        long endRemove150 = System.nanoTime();
        System.out.println("Time to remove 150 tasks: " + (endRemove150 - startRemove150) / 1_000_000.0 + " ms");
    }
}

