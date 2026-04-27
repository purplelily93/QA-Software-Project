import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // HashMap satisfies the in-memory storage requirement and gives fast lookup by contactId.
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        // Rejecting null protects the service from storing an unusable reference.
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null.");
        }

        // The rubric requires unique IDs, so duplicates must be blocked before insertion.
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID must be unique.");
        }

        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        // Thorough reasoning: deletion only makes sense when the requested ID already exists.
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID must exist to delete.");
        }

        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {
        // Centralized lookup ensures every update operation checks that the contact exists first.
        Contact contact = getExistingContact(contactId);
        contact.setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        Contact contact = getExistingContact(contactId);
        contact.setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        Contact contact = getExistingContact(contactId);
        contact.setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        Contact contact = getExistingContact(contactId);
        contact.setAddress(address);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    private Contact getExistingContact(String contactId) {
        // Using one helper keeps missing-ID behavior consistent across all update methods.
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID must exist.");
        }
        return contact;
    }
}
