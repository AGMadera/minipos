package com.agmadera.minipos.stock.services.impl;

import com.agmadera.minipos.stock.entities.Address;
import com.agmadera.minipos.stock.repositories.AddressRepository;
import com.agmadera.minipos.stock.services.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    @Override
    @Transactional(readOnly = true)
    public Address getAddress(UUID uuid) {
        return addressRepository.findById(uuid).orElseThrow(() ->
                new RuntimeException("Address not found with id: " + uuid));

    }

    @Override
    @Transactional
    public Address updateAddress(UUID uuid, Address updatedAddress) {
        Address existingAddress = getAddress(uuid);
        // Actualiza todos los campos que pueden modificarse
        existingAddress.setStreet(updatedAddress.getStreet());
        existingAddress.setExteriorNum(updatedAddress.getExteriorNum());
        existingAddress.setState(updatedAddress.getState());
        existingAddress.setZipCode(updatedAddress.getZipCode());
        existingAddress.setCountyTownship(updatedAddress.getCountyTownship());
        existingAddress.setInteriorNum(updatedAddress.getInteriorNum());
        existingAddress.setReference1(updatedAddress.getReference1());
        existingAddress.setReference2(updatedAddress.getReference2());

        return addressRepository.save(existingAddress);
    }
}
