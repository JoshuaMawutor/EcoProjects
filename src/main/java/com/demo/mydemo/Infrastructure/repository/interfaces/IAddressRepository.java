package com.demo.mydemo.Infrastructure.repository.interfaces;

import com.demo.mydemo.domain.entitties.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAddressRepository extends JpaRepository<Address, Long> {

}
