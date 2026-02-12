package com.msvc.spring.graphql.model.projections;

import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import com.msvc.spring.graphql.model.enums.TipoCuenta;
import org.springframework.data.rest.core.config.Projection;

@Projection(types = CuentaBancaria.class,name = "p1")
public interface CuentaProjection {

    public String getId();

    public TipoCuenta getTipoCuenta();

    public Double getBalance();

}
