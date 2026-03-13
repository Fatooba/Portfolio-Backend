package com.fatooba.portfolio_backend.controller;

import com.fatooba.portfolio_backend.entity.ContactMessage;
import com.fatooba.portfolio_backend.service.ContactService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:5173")

public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ContactMessage sendMessage(@RequestBody ContactMessage message) {
        return contactService.saveMessage(message);
    }
}