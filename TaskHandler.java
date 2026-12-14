import java.util.ArrayList;
import java.util.List;

public class TaskHandler {
    private final int maxTasks = 100;

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public int getMaxTasks() {
        return maxTasks;
    }

    public boolean isFull() {
        return tasks.size() >= maxTasks;
    }

    public void addTask(String name, String description, String deadline, int priority) {
        if (isFull()) {
            throw new IllegalStateException("Достигнут лимит задач.");
        }
        if (priority < 1 || priority > 3) {
            throw new IllegalArgumentException("Приоритет должен быть от 1 до 3.");
        }

        tasks.add(new Task(priority, deadline, description, name, nextId, false));
        nextId++;
    }

    public Task deleteTask(int taskNumber) {
        return tasks.remove(taskNumber - 1);
    }

    public CompletionResult completeTask(int taskNumber) {
        Task task = tasks.get(taskNumber - 1);
        boolean alreadyCompleted = task.getStatus();
        task.setStatus(true);
        return new CompletionResult(task.getName(), alreadyCompleted);
    }

    public record CompletionResult(String taskName, boolean alreadyCompleted) {
    }
}
