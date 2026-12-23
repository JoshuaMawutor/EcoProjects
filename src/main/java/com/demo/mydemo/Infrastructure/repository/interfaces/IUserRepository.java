package com.demo.mydemo.Infrastructure.repository.interfaces;

import com.demo.mydemo.domain.entitties.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends JpaRepository<User, Long> {

}
