import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    private Contact sampleContact() {
        return new Contact("C100", "Cynthia", "Turner", "5551234567", "100 Main Street");
    }

    @Test
    void addsContactAndFindsItById() {
        Contact contact = sampleContact();

        service.addContact(contact);

        assertEquals(1, service.size());
        assertEquals(contact, service.getContact("C100"));
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
        assertEquals(0, service.size());
    }

    @Test
    void rejectsDuplicateContactId() {
        service.addContact(sampleContact());

        assertThrows(IllegalArgumentException.class, () -> service.addContact(sampleContact()));
        assertEquals(1, service.size());
    }

    @Test
    void deletesContactById() {
        service.addContact(sampleContact());

        service.deleteContact("C100");

        assertEquals(0, service.size());
        assertThrows(IllegalArgumentException.class, () -> service.getContact("C100"));
    }

    @Test
    void rejectsDeleteForUnknownId() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
    }

    @Test
    void updatesAllowedFieldsWithoutChangingId() {
        service.addContact(sampleContact());

        service.updateContact("C100", "Taylor", "Morgan", "2125550100", "25 Oak Avenue");

        Contact updated = service.getContact("C100");
        assertEquals("C100", updated.getContactId());
        assertEquals("Taylor", updated.getFirstName());
        assertEquals("Morgan", updated.getLastName());
        assertEquals("2125550100", updated.getPhone());
        assertEquals("25 Oak Avenue", updated.getAddress());
    }

    @Test
    void updatesEachContactFieldIndependentlyAndPreservesTheOthers() {
        service.addContact(sampleContact());

        service.updateContact("C100", "Taylor", null, null, null);
        Contact afterFirstName = service.getContact("C100");
        assertEquals("Taylor", afterFirstName.getFirstName());
        assertEquals("Turner", afterFirstName.getLastName());
        assertEquals("5551234567", afterFirstName.getPhone());
        assertEquals("100 Main Street", afterFirstName.getAddress());

        service.updateContact("C100", null, "Morgan", null, null);
        service.updateContact("C100", null, null, "2125550100", null);
        service.updateContact("C100", null, null, null, "25 Oak Avenue");

        Contact updated = service.getContact("C100");
        assertEquals("C100", updated.getContactId());
        assertEquals("Taylor", updated.getFirstName());
        assertEquals("Morgan", updated.getLastName());
        assertEquals("2125550100", updated.getPhone());
        assertEquals("25 Oak Avenue", updated.getAddress());
    }

    @Test
    void rejectsUpdateWhenNoFieldsAreProvided() {
        service.addContact(sampleContact());

        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("C100", null, null, null, null));

        Contact unchanged = service.getContact("C100");
        assertEquals("Cynthia", unchanged.getFirstName());
        assertEquals("Turner", unchanged.getLastName());
        assertEquals("5551234567", unchanged.getPhone());
        assertEquals("100 Main Street", unchanged.getAddress());
    }

    @Test
    void rejectsUpdateForUnknownId() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("missing", "Taylor", "Morgan", "2125550100", "25 Oak Avenue"));
    }

    @Test
    void invalidUpdateDoesNotPartiallyChangeStoredContact() {
        service.addContact(sampleContact());

        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("C100", "Changed", "Morgan", "123", "25 Oak Avenue"));

        Contact unchanged = service.getContact("C100");
        assertEquals("Cynthia", unchanged.getFirstName());
        assertEquals("Turner", unchanged.getLastName());
        assertEquals("5551234567", unchanged.getPhone());
        assertEquals("100 Main Street", unchanged.getAddress());
    }
}
