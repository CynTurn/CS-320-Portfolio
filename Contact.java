public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        this.contactId = validateRequiredText(contactId, "contactId", 10);
        this.firstName = validateRequiredText(firstName, "firstName", 10);
        this.lastName = validateRequiredText(lastName, "lastName", 10);
        this.phone = validatePhone(phone);
        this.address = validateRequiredText(address, "address", 30);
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
        this.firstName = validateRequiredText(firstName, "firstName", 10);
    }

    public void setLastName(String lastName) {
        this.lastName = validateRequiredText(lastName, "lastName", 10);
    }

    public void setPhone(String phone) {
        this.phone = validatePhone(phone);
    }

    public void setAddress(String address) {
        this.address = validateRequiredText(address, "address", 30);
    }

    private static String validateRequiredText(String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " is required");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " cannot exceed " + maxLength + " characters");
        }
        return value;
    }

    private static String validatePhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("phone must contain exactly 10 digits");
        }
        return phone;
    }
}
