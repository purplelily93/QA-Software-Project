import static org.junit.jupiter.api.Assertions.assertEquals;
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
public class ContactServiceTest {

    @Test
    public void testAddContactWithUniqueId() {
        // Black-box/specification-based test: using only the rubric requirements, this verifies that a valid contact with a unique ID is accepted by the service.
        // Association to code: the test exercises addContact() and confirms the storage path works for valid input.
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        service.addContact(contact);

        // Reasoning: retrieving the same object proves the add operation worked.
        assertEquals(contact, service.getContact("100"));
    }

    @Test
    public void testAddContactRejectsNullContact() {
        // Black-box negative test: from the service contract, a null contact is invalid input and must be rejected.
        // Association to code: this directly exercises the null guard in addContact().
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    public void testAddContactRejectsDuplicateId() {
        // Black-box negative test: the rubric says IDs must be unique, so this specification-based case verifies duplicate input is rejected.
        // Association to code: this drives the duplicate check branch in addContact().
        ContactService service = new ContactService();
        Contact first = new Contact("100", "Nicole", "Lumbert", "1234567890", "123 Main Street");
        Contact second = new Contact("100", "Nikki", "Smith", "0987654321", "456 Oak Avenue");

        service.addContact(first);

        assertThrows(IllegalArgumentException.class, () -> service.addContact(second));
    }

    @Test
    public void testDeleteContactById() {
        // Black-box positive test: the rubric requires deleting contacts by ID, so this verifies successful deletion of an existing record.
        // Association to code: this exercises addContact(), deleteContact(), and getContact() together.
        ContactService service = new ContactService();
        Contact contact = new Contact("200", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("200");

        // Null on lookup confirms the contact is no longer present.
        assertNull(service.getContact("200"));
    }

    @Test
    public void testUpdateContactFieldsById() {
        // Black-box/specification-based test: this maps directly to the rubric requirement that first name, last name, phone, and address are updatable by contactId.
        // Association to code: each update method is invoked once so the test demonstrates how the documented requirement connects to the implementation.
        ContactService service = new ContactService();
        Contact contact = new Contact("300", "Nicole", "Lumbert", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateFirstName("300", "Nikki");
        service.updateLastName("300", "Smith");
        service.updatePhone("300", "0987654321");
        service.updateAddress("300", "456 Oak Avenue");

        Contact updatedContact = service.getContact("300");
        assertEquals("Nikki", updatedContact.getFirstName());
        assertEquals("Smith", updatedContact.getLastName());
        assertEquals("0987654321", updatedContact.getPhone());
        assertEquals("456 Oak Avenue", updatedContact.getAddress());
    }

    @Test
    public void testUpdateRequiresExistingContactId() {
        // Black-box negative test: because the requirement implies updates apply to existing contacts, a missing ID must fail.
        // Association to code: this exercises the getExistingContact() validation path.
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("999", "Nikki"));
    }

    @Test
    public void testDeleteRequiresExistingContactId() {
        // Black-box negative test: deleting a non-existent record should be rejected instead of silently passing.
        // Association to code: this covers the missing-ID branch in deleteContact().
        ContactService service = new ContactService();
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    public void testUpdateMethodsReuseFieldValidation() {
        // Mixed technique test: this is specification-based because the invalid values come from the rubric, and it also gives white-box confidence because all service update methods funnel into field validation logic.
        // Equivalence partitioning is used here: values outside the allowed partitions (null, too long, wrong length phone) are grouped as invalid inputs.
        ContactService service = new ContactService();
        Contact contact = new Contact("400", "Nicole", "Lumbert", "1234567890", "123 Main Street");
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("400", "Christopher"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("400", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("400", "12345"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("400", "1234567890123456789012345678901"));
    }
}
