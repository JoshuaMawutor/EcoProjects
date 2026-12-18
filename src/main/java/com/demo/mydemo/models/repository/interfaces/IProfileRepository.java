package com.demo.mydemo.models.repository.interfaces;

import com.demo.mydemo.domain.entitties.Profile;
import org.springframework.data.repository.CrudRepository;

public interface IProfileRepository extends CrudRepository<Profile, Long> {


}
