package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Smith",
                "1234567890", "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContact("12345"));
    }

    @Test
    void testDuplicateContactId() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact("12345", "John", "Smith",
                "1234567890", "123 Main Street");

        Contact contact2 = new Contact("12345", "Jane", "Doe",
                "9876543210", "456 Oak Street");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () ->
                service.addContact(contact2));
    }

    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("12345", "John", "Smith",
                "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () ->
                service.getContact("12345"));
    }

    @Test
    void testDeleteMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () ->
                service.deleteContact("99999"));
    }

    @Test
    void testUpdateFirstName() {
        ContactService service = createService();

        service.updateFirstName("12345", "James");

        assertEquals("James", service.getContact("12345").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        ContactService service = createService();

        service.updateLastName("12345", "Brown");

        assertEquals("Brown", service.getContact("12345").getLastName());
    }

    @Test
    void testUpdatePhone() {
        ContactService service = createService();

        service.updatePhone("12345", "9876543210");

        assertEquals("9876543210", service.getContact("12345").getPhone());
    }

    @Test
    void testUpdateAddress() {
        ContactService service = createService();

        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street", service.getContact("12345").getAddress());
    }

    @Test
    void testUpdateMissingContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () ->
                service.updateFirstName("99999", "James"));
    }

    private ContactService createService() {
        ContactService service = new ContactService();

        Contact contact = new Contact("12345", "John", "Smith",
                "1234567890", "123 Main Street");

        service.addContact(contact);

        return service;
    }
}