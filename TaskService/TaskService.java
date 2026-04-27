import java.util.HashMap;
import java.util.Map;

public class TaskService {
    // In-memory map satisfies the project requirement to avoid database storage.
    private final Map<String, Task> tasks = new HashMap<>();

    public void addTask(Task task) {
        // Null tasks are blocked because they cannot be meaningfully managed.
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }

        // Unique IDs are required, so duplicates must be rejected.
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID must be unique.");
        }

        tasks.put(task.getTaskId(), task);
    }

    public void deleteTask(String taskId) {
        // Thorough reasoning: remove only when the requested ID exists.
        if (taskId == null || !tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found.");
        }

        tasks.remove(taskId);
    }

    public void updateTaskName(String taskId, String newName) {
        Task task = getTaskOrThrow(taskId);
        task.setName(newName);
    }

    public void updateTaskDescription(String taskId, String newDescription) {
        Task task = getTaskOrThrow(taskId);
        task.setDescription(newDescription);
    }

    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }

    private Task getTaskOrThrow(String taskId) {
        // Centralizing lookup avoids duplicated missing-ID logic in update methods.
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        return task;
    }
}
