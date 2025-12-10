package com.example.coursereg.repository;

import com.example.coursereg.model.Courseregister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Courseregiter extends JpaRepository<Courseregister,Integer> {

}
