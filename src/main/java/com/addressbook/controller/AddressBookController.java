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

    @PostMapping("/contact")
    public Contact addContact(@RequestBody Contact contact) {
        return service.addContact(contact);
    }

    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return service.getContacts();
    }

    // UC3 Edit Contact
    @PutMapping("/contact/{firstName}")
    public Contact editContact(
            @PathVariable String firstName,
            @RequestBody Contact updatedContact) {

        return service.editContact(firstName, updatedContact);
    }
}