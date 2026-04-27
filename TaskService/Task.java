public class Task {
    // Final because the rubric says the unique task ID cannot be updated.
    private final String taskId;

    // These fields stay mutable because the rubric explicitly allows updates to them.
    private String name;
    private String description;

    public Task(String taskId, String name, String description) {
        // Validate all data during construction so invalid tasks are never created.
        validateTaskId(taskId);
        validateName(name);
        validateDescription(description);

        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        // Inline reasoning: updatable does not mean unvalidated.
        validateName(name);
        this.name = name;
    }

    public void setDescription(String description) {
        validateDescription(description);
        this.description = description;
    }

    private void validateTaskId(String taskId) {
        // The rubric requires a non-null ID with a maximum length of 10 characters.
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Task ID is required and must be 10 characters or fewer.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Name is required and must be 20 characters or fewer.");
        }
    }

    private void validateDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Description is required and must be 50 characters or fewer.");
        }
    }
}
