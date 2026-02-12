package com.msvc.spring.graphql.services;


import com.msvc.spring.graphql.model.dtos.CuentaBancariaRequestDto;
import com.msvc.spring.graphql.model.dtos.CuentaBancariaResponseDto;

public interface CuentaBancariaService {

    CuentaBancariaResponseDto addCuenta(CuentaBancariaRequestDto cuentaBancariaRequestDto);

    CuentaBancariaResponseDto updateCuenta(String id, CuentaBancariaRequestDto cuentaBancariaRequestDto);


}
