package org.example.addressbookapp.controller;

import lombok.extern.flogger.Flogger;
import lombok.extern.slf4j.Slf4j;
import org.example.addressbookapp.dto.ContactRequestDTO;
import org.example.addressbookapp.dto.ContactResponseDTO;
import org.example.addressbookapp.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    //UC 1 -Create contact
    @PostMapping
    public ResponseEntity<ContactResponseDTO> createContact(@RequestBody ContactRequestDTO contactRequestDTO){
        ContactResponseDTO contact = contactService.createContact(contactRequestDTO);
        return new ResponseEntity<>(contact, HttpStatus.CREATED);
    }

}
