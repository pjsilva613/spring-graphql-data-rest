package com.msvc.spring.graphql.model.mappers;


import com.msvc.spring.graphql.model.dtos.CuentaBancariaResponseDto;
import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class CuentaBancariaMapper {

    public CuentaBancariaResponseDto fromCuentaBancaria(CuentaBancaria cuentaBancaria){
        CuentaBancariaResponseDto cuentaBancariaResponseDto = new CuentaBancariaResponseDto();
        BeanUtils.copyProperties(cuentaBancaria,cuentaBancariaResponseDto);
        return cuentaBancariaResponseDto;
    }

}
