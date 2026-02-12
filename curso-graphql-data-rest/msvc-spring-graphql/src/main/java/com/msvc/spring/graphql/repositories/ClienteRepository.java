package com.msvc.spring.graphql.repositories;

import com.msvc.spring.graphql.model.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {

}
