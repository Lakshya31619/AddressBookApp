package com.addressbook.controller;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService service;

    public AddressBookController(AddressBookService service) {
        this.service = service;
    }

    // UC6 - Create AddressBook
    @PostMapping("/create/{name}")
    public String createAddressBook(@PathVariable String name) {
        return service.createAddressBook(name);
    }

    // UC5 + Duplicate Check
    @PostMapping("/{bookName}/contact")
    public String addContact(
            @PathVariable String bookName,
            @RequestBody Contact contact) {

        Contact savedContact = service.addContact(bookName, contact);

        if (savedContact == null) {
            return "Duplicate contact OR AddressBook not found";
        }

        return "Contact added successfully";
    }

    // Get all contacts
    @GetMapping("/{bookName}/contacts")
    public Object getContacts(@PathVariable String bookName) {

        List<Contact> contacts = service.getContacts(bookName);

        if (contacts == null) {
            return "AddressBook not found";
        }

        return contacts;
    }

    // UC3 - Edit Contact
    @PutMapping("/{bookName}/contact/{firstName}")
    public Object editContact(
            @PathVariable String bookName,
            @PathVariable String firstName,
            @RequestBody Contact updatedContact) {

        Contact edited = service.editContact(bookName, firstName, updatedContact);

        if (edited == null) {
            return "Contact or AddressBook not found";
        }

        return edited;
    }

    // UC4 - Delete Contact
    @DeleteMapping("/{bookName}/contact/{firstName}")
    public String deleteContact(
            @PathVariable String bookName,
            @PathVariable String firstName) {

        boolean deleted = service.deleteContact(bookName, firstName);

        if (deleted) {
            return "Contact deleted successfully";
        } else {
            return "Contact or AddressBook not found";
        }
    }
}