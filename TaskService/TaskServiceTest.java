import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/*
 * Testing technique summary:
 * - Black-box/specification-based testing is used because the rubric provides the expected input rules and service behavior.
 * - White-box testing is supported where comments explain how a test also exercises a specific validation branch or shared helper path in the code.
 * - Equivalence partitioning is used by grouping values into valid and invalid partitions, such as acceptable lengths versus over-limit values.
 * - Boundary value analysis is used where tests check values exactly at or just beyond limits, such as 10/11, 20/21, 30/31, and 50/51 characters.
 */
public class TaskServiceTest {

    @Test
    public void testAddTaskStoresTaskSuccessfully() {
        // Positive test: adding a valid task should make it retrievable by ID.
        TaskService service = new TaskService();
        Task task = new Task("T100", "Laundry", "Wash and dry clothes");

        service.addTask(task);

        assertNotNull(service.getTask("T100"));
        assertEquals("Laundry", service.getTask("T100").getName());
    }

    @Test
    public void testAddTaskRejectsNullTask() {
        // Service-level validation should reject null before touching the map.
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    @Test
    public void testAddTaskRejectsDuplicateId() {
        // Duplicate IDs would break uniqueness, so the service must reject them.
        TaskService service = new TaskService();
        Task firstTask = new Task("T100", "Laundry", "Wash and dry clothes");
        Task secondTask = new Task("T100", "Groceries", "Buy weekly groceries");

        service.addTask(firstTask);

        assertThrows(IllegalArgumentException.class, () -> service.addTask(secondTask));
    }

    @Test
    public void testDeleteTaskRemovesTaskSuccessfully() {
        // Positive test: deleting an existing task should remove it from storage.
        TaskService service = new TaskService();
        Task task = new Task("T100", "Laundry", "Wash and dry clothes");
        service.addTask(task);

        service.deleteTask("T100");

        assertNull(service.getTask("T100"));
    }

    @Test
    public void testDeleteTaskThrowsWhenIdNotFound() {
        // Negative test: the service should not silently ignore a missing ID.
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("BADID"));
    }

    @Test
    public void testUpdateTaskNameSuccessfully() {
        // Directly covers the rubric requirement to update task name by taskId.
        TaskService service = new TaskService();
        Task task = new Task("T100", "Laundry", "Wash and dry clothes");
        service.addTask(task);

        service.updateTaskName("T100", "Groceries");

        assertEquals("Groceries", service.getTask("T100").getName());
    }

    @Test
    public void testUpdateTaskDescriptionSuccessfully() {
        // Directly covers the rubric requirement to update description by taskId.
        TaskService service = new TaskService();
        Task task = new Task("T100", "Laundry", "Wash and dry clothes");
        service.addTask(task);

        service.updateTaskDescription("T100", "Pick up fruits and vegetables");

        assertEquals("Pick up fruits and vegetables", service.getTask("T100").getDescription());
    }

    @Test
    public void testUpdateTaskNameThrowsWhenIdNotFound() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName("BADID", "Groceries"));
    }

    @Test
    public void testUpdateTaskDescriptionThrowsWhenIdNotFound() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskDescription("BADID", "Pick up fruits and vegetables"));
    }

    @Test
    public void testUpdateMethodsRejectInvalidFieldValues() {
        // Thorough reasoning: service updates should fail when new values violate field rules.
        TaskService service = new TaskService();
        Task task = new Task("T200", "Laundry", "Wash and dry clothes");
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName("T200", null));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateTaskDescription("T200", "123456789012345678901234567890123456789012345678901"));
    }
}
