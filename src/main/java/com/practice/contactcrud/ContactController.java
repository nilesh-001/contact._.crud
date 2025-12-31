package com.practice.contactcrud;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contacts")
@CrossOrigin(origins = "*")
public class ContactController {

    private List<Contact> contacts = new ArrayList<>();

    // CREATE
    @PostMapping
    public String addContact(@RequestBody Contact contact) {
        contacts.add(contact);
        return "Contact added successfully";
    }

    // READ
    @GetMapping
    public List<Contact> getAllContacts() {
        return contacts;
    }

    // UPDATE (SAFE)
    @PutMapping("/{id}")
    public String updateContact(@PathVariable int id,
                                @RequestBody Map<String, String> body) {

        String name = body.get("name");
        String phone = body.get("phone");

        if (name == null || phone == null) {
            return "Invalid update data";
        }

        for (Contact c : contacts) {
            if (c.getId() == id) {
                c.setName(name);
                c.setPhone(phone);
                return "Contact updated successfully";
            }
        }
        return "Contact not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable int id) {
        boolean removed = contacts.removeIf(c -> c.getId() == id);
        return removed ? "Contact deleted successfully" : "Contact not found";
    }
}
