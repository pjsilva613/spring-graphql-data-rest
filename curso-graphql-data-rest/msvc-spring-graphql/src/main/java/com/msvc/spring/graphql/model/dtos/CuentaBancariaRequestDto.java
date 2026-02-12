package com.msvc.spring.graphql.model.dtos;


import com.msvc.spring.graphql.model.enums.TipoCuenta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CuentaBancariaRequestDto {

    private double balance;
    private String divisa;
    private TipoCuenta tipoCuenta;

}
