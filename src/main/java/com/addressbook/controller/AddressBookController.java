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

    // UC6
    @PostMapping("/create/{name}")
    public String createAddressBook(@PathVariable String name) {
        return service.createAddressBook(name);
    }

    // UC5 
    @PostMapping("/{bookName}/contact")
    public Contact addContact(
            @PathVariable String bookName,
            @RequestBody Contact contact) {

        return service.addContact(bookName, contact);
    }

    @GetMapping("/{bookName}/contacts")
    public List<Contact> getContacts(@PathVariable String bookName) {
        return service.getContacts(bookName);
    }

    // UC3
    @PutMapping("/{bookName}/contact/{firstName}")
    public Contact editContact(
            @PathVariable String bookName,
            @PathVariable String firstName,
            @RequestBody Contact updatedContact) {

        return service.editContact(bookName, firstName, updatedContact);
    }

    // UC4
    @DeleteMapping("/{bookName}/contact/{firstName}")
    public String deleteContact(
            @PathVariable String bookName,
            @PathVariable String firstName) {

        boolean deleted = service.deleteContact(bookName, firstName);

        if (deleted) {
            return "Contact deleted successfully";
        } else {
            return "Contact not found";
        }
    }
}