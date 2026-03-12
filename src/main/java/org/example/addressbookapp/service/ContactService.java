package org.example.addressbookapp.service;

import org.example.addressbookapp.dto.ContactRequestDTO;
import org.example.addressbookapp.dto.ContactResponseDTO;
import org.example.addressbookapp.entity.ContactEntity;
import org.example.addressbookapp.repository.ContactRepository;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public ContactResponseDTO createContact(ContactRequestDTO contactRequestDTO) {
        // Convert DTO → Entity
        ContactEntity contactEntity=new ContactEntity();

        contactEntity.setFirstName(contactRequestDTO.getFirstName());
        contactEntity.setLastName(contactRequestDTO.getLastName());
        contactEntity.setAddress(contactRequestDTO.getAddress());
        contactEntity.setCity(contactRequestDTO.getCity());
        contactEntity.setState(contactRequestDTO.getState());
        contactEntity.setZip(contactRequestDTO.getZip());
        contactEntity.setPhoneNumber(contactRequestDTO.getPhoneNumber());
        contactEntity.setEmail(contactRequestDTO.getEmail());

        // Save to DB
        ContactEntity saved = contactRepository.save(contactEntity);

        //converting the savedEntity into response dto
        ContactResponseDTO responseDTO=new ContactResponseDTO();
        responseDTO.setId(saved.getId());
        responseDTO.setMessage("successfully created");

        return responseDTO;
    }
}
