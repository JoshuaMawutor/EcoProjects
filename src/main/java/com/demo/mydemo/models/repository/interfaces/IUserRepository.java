package com.demo.mydemo.models.repository.interfaces;

import com.demo.mydemo.domain.entitties.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepository extends CrudRepository<User, Long> {

}
