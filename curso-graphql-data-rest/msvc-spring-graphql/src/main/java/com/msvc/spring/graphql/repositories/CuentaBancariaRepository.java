package com.msvc.spring.graphql.repositories;

import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import com.msvc.spring.graphql.model.enums.TipoCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource
public interface CuentaBancariaRepository extends JpaRepository<CuentaBancaria,String> {

    @RestResource(path = "/byType")
    List<CuentaBancaria> findByTipoCuenta(@Param("t") TipoCuenta tipoCuenta);

}
