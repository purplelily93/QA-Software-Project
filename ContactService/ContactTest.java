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
public class ContactTest {

    @Test
    public void testValidContactCreation() {
        // Positive test: valid input should build a usable Contact object.
        Contact contact = new Contact("12345", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        // Inline statements verify each constructor argument was stored correctly.
        assertEquals("12345", contact.getContactId());
        assertEquals("Nicole", contact.getFirstName());
        assertEquals("Lumbert", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    public void testContactIdCannotBeNull() {
        // Negative test: null IDs violate the rubric and must be rejected.
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "Nicole", "Lumbert", "1234567890", "123 Main Street"));
    }

    @Test
    public void testContactIdCannotBeLongerThanTenCharacters() {
        // Boundary test: 11 characters crosses the maximum length allowed by the rubric.
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "Nicole", "Lumbert", "1234567890", "123 Main Street"));
    }

    @Test
    public void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", null, "Lumbert", "1234567890", "123 Main Street"));
    }

    @Test
    public void testFirstNameCannotBeLongerThanTenCharacters() {
        // Boundary reasoning: a value above 10 characters must fail.
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Christopher", "Lumbert", "1234567890", "123 Main Street"));
    }

    @Test
    public void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", null, "1234567890", "123 Main Street"));
    }

    @Test
    public void testLastNameCannotBeLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Longlastname", "1234567890", "123 Main Street"));
    }

    @Test
    public void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Lumbert", null, "123 Main Street"));
    }

    @Test
    public void testPhoneMustBeExactlyTenDigits() {
        // One invalid case checks length; the second checks non-digit content.
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Lumbert", "12345", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Lumbert", "123456789A", "123 Main Street"));
    }

    @Test
    public void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Lumbert", "1234567890", null));
    }

    @Test
    public void testAddressCannotBeLongerThanThirtyCharacters() {
        // Boundary test: 31 characters exceeds the maximum allowed address length.
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Nicole", "Lumbert", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    public void testUpdatableFieldsCanBeUpdatedWithValidValues() {
        // This verifies the rubric's updatable fields requirement.
        Contact contact = new Contact("12345", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        contact.setFirstName("Nikki");
        contact.setLastName("Smith");
        contact.setPhone("0987654321");
        contact.setAddress("456 Oak Avenue");

        // Each assertion confirms the update was applied to the intended field.
        assertEquals("Nikki", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("456 Oak Avenue", contact.getAddress());
    }

    @Test
    public void testSettersRejectInvalidValues() {
        // Additional coverage: updates should enforce the same rules as construction.
        Contact contact = new Contact("12345", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Christopher"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("1234ABCD"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("1234567890123456789012345678901"));
    }
}
