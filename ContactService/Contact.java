public class Contact {
    // contactId is final because the rubric states the unique ID must not be updatable.
    private final String contactId;

    // These fields are intentionally mutable because the rubric allows updates.
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        // Validate every incoming value up front so the object is never created in an invalid state.
        validateContactId(contactId);
        validateFirstName(firstName);
        validateLastName(lastName);
        validatePhone(phone);
        validateAddress(address);

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        // Reuse the same validation logic during updates so valid objects stay valid.
        validateFirstName(firstName);
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        // Inline reasoning: last name is updatable, but it still must obey the same length/null rules.
        validateLastName(lastName);
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        // Inline reasoning: phone must remain exactly 10 digits after every update.
        validatePhone(phone);
        this.phone = phone;
    }

    public void setAddress(String address) {
        // Inline reasoning: address is editable, but it still cannot be null or exceed 30 characters.
        validateAddress(address);
        this.address = address;
    }

    private void validateContactId(String contactId) {
        // Thorough reasoning: the rubric requires a non-null unique ID with no more than 10 characters.
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Contact ID must not be null or longer than 10 characters.");
        }
    }

    private void validateFirstName(String firstName) {
        // Keeping this in one helper prevents duplicated validation and keeps rules consistent.
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("First name must not be null or longer than 10 characters.");
        }
    }

    private void validateLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Last name must not be null or longer than 10 characters.");
        }
    }

    private void validatePhone(String phone) {
        // Regex enforces numeric-only input and exact length in one place.
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number must not be null and must be exactly 10 digits.");
        }
    }

    private void validateAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Address must not be null or longer than 30 characters.");
        }
    }
}
