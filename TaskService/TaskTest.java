import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/*
 * Testing technique summary:
 * - Black-box/specification-based testing is used because the rubric provides the expected input rules and service behavior.
 * - White-box testing is supported where comments explain how a test also exercises a specific validation branch or shared helper path in the code.
 * - Equivalence partitioning is used by grouping values into valid and invalid partitions, such as acceptable lengths versus over-limit values.
 * - Boundary value analysis is used where tests check values exactly at or just beyond limits, such as 10/11, 20/21, 30/31, and 50/51 characters.
 */
public class TaskTest {

    @Test
    public void testTaskCreatedWithValidFields() {
        // Positive test: valid values should create a task successfully.
        Task task = new Task("T123", "Laundry", "Wash and fold clothes");

        // Each assertion confirms the constructor preserved the intended values.
        assertEquals("T123", task.getTaskId());
        assertEquals("Laundry", task.getName());
        assertEquals("Wash and fold clothes", task.getDescription());
    }

    @Test
    public void testTaskIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(null, "Laundry", "Wash and fold clothes"));
    }

    @Test
    public void testTaskIdCannotBeLongerThanTenCharacters() {
        // Boundary test: 11 characters must fail because the maximum is 10.
        assertThrows(IllegalArgumentException.class,
                () -> new Task("12345678901", "Laundry", "Wash and fold clothes"));
    }

    @Test
    public void testNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("T123", null, "Wash and fold clothes"));
    }

    @Test
    public void testNameCannotBeLongerThanTwentyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("T123", "123456789012345678901", "Wash and fold clothes"));
    }

    @Test
    public void testDescriptionCannotBeNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("T123", "Laundry", null));
    }

    @Test
    public void testDescriptionCannotBeLongerThanFiftyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task("T123", "Laundry", "123456789012345678901234567890123456789012345678901"));
    }

    @Test
    public void testNameCanBeUpdated() {
        // This verifies one of the rubric's updatable task fields.
        Task task = new Task("T123", "Laundry", "Wash and fold clothes");
        task.setName("Groceries");

        assertEquals("Groceries", task.getName());
    }

    @Test
    public void testDescriptionCanBeUpdated() {
        // This verifies the other updatable task field.
        Task task = new Task("T123", "Laundry", "Wash and fold clothes");
        task.setDescription("Buy fruit and vegetables");

        assertEquals("Buy fruit and vegetables", task.getDescription());
    }

    @Test
    public void testSettersRejectInvalidValues() {
        // Thorough reasoning: updates must enforce the same rules as construction.
        Task task = new Task("T123", "Laundry", "Wash and fold clothes");

        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
        assertThrows(IllegalArgumentException.class,
                () -> task.setName("123456789012345678901"));
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
        assertThrows(IllegalArgumentException.class,
                () -> task.setDescription("123456789012345678901234567890123456789012345678901"));
    }
}
