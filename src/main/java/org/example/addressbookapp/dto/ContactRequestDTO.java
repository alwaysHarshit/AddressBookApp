package org.example.addressbookapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactRequestDTO {

    private String firstName;
    private String lastName;

    private String address;
    private String city;
    private String state;
    private String zip;

    private String phoneNumber;

    private String email;

    @Override
    public String toString() {
        return "ContactRequestDTO{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zip='" + zip + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}