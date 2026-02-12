package com.msvc.spring.graphql.services.impl;

import com.msvc.spring.graphql.model.dtos.CuentaBancariaRequestDto;
import com.msvc.spring.graphql.model.dtos.CuentaBancariaResponseDto;
import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import com.msvc.spring.graphql.model.mappers.CuentaBancariaMapper;
import com.msvc.spring.graphql.repositories.CuentaBancariaRepository;
import com.msvc.spring.graphql.services.CuentaBancariaService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class CuentaBancariaServiceImpl implements CuentaBancariaService {

    private final CuentaBancariaRepository cuentaBancariaRepository;
    private final CuentaBancariaMapper cuentaBancariaMapper;


    @Override
    public CuentaBancariaResponseDto addCuenta(CuentaBancariaRequestDto cuentaBancariaRequestDto) {
        CuentaBancaria cuentaBancaria = CuentaBancaria.builder()
                .id(UUID.randomUUID().toString())
                .fechaCreacion(LocalDate.now())
                .balance(cuentaBancariaRequestDto.getBalance())
                .tipoCuenta(cuentaBancariaRequestDto.getTipoCuenta())
                .divisa(cuentaBancariaRequestDto.getDivisa())
                .build();

        CuentaBancaria cuentaBancariaBBDD = cuentaBancariaRepository.save(cuentaBancaria);
        CuentaBancariaResponseDto cuentaBancariaResponseDto = cuentaBancariaMapper.fromCuentaBancaria(cuentaBancariaBBDD);
        return cuentaBancariaResponseDto;
    }

    @Override
    public CuentaBancariaResponseDto updateCuenta(String id, CuentaBancariaRequestDto cuentaBancariaRequestDto) {
        CuentaBancaria cuentaBancaria = CuentaBancaria.builder()
                .id(id)
                .fechaCreacion(LocalDate.now())
                .balance(cuentaBancariaRequestDto.getBalance())
                .tipoCuenta(cuentaBancariaRequestDto.getTipoCuenta())
                .divisa(cuentaBancariaRequestDto.getDivisa())
                .build();

        CuentaBancaria cuentaBancariaBBDD = cuentaBancariaRepository.save(cuentaBancaria);
        CuentaBancariaResponseDto cuentaBancariaResponseDto = cuentaBancariaMapper.fromCuentaBancaria(cuentaBancariaBBDD);
        return cuentaBancariaResponseDto;
    }
}
