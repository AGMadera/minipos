package com.agmadera.minipos.stock.repositories;

import com.agmadera.minipos.stock.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AddressRepository extends BaseRepository<Address> {

    //Optional<Address> getAddressBy(UUID uuid);

}
