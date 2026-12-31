package com.example.studentmanagement.dto;

import com.example.studentmanagement.entity.Address;

public record AddressResponse(
        Long id,
        String city,
        String state,
        String country
) {

    public static AddressResponse from(Address address) {

        if (address == null) {
            return null;
        }

        return new AddressResponse(
                address.getId(),
                address.getCity(),
                address.getState(),
                address.getCountry()
        );
    }
}