package com.addressbook.controller;

import com.addressbook.model.Contact;
import com.addressbook.service.AddressBookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    private final AddressBookService addressBookService;

    public AddressBookController(AddressBookService addressBookService) {
        this.addressBookService = addressBookService;
    }

    // Create Contact
    @PostMapping("/contact")
    public Contact createContact(@RequestBody Contact contact) {
        return addressBookService.addContact(contact);
    }

    // View All Contacts
    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return addressBookService.getAllContacts();
    }
}