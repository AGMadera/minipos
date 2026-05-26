package com.agmadera.minipos.stock.services;

import com.agmadera.minipos.stock.entities.Address;

import java.util.UUID;

public interface AddressService {
    Address getAddress(UUID uuid);
    Address updateAddress(UUID uuid, Address updatedAddress);
}
