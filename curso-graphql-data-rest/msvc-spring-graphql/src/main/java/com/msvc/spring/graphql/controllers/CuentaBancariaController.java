package com.msvc.spring.graphql.controllers;

import com.msvc.spring.graphql.model.dtos.CuentaBancariaRequestDto;
import com.msvc.spring.graphql.model.dtos.CuentaBancariaResponseDto;
import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import com.msvc.spring.graphql.repositories.CuentaBancariaRepository;
import com.msvc.spring.graphql.services.CuentaBancariaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class CuentaBancariaController {

    private final CuentaBancariaRepository cuentaBancariaRepository;
    private final CuentaBancariaService cuentaBancariaService;


    @GetMapping("/cuentas")
    public List<CuentaBancaria> listarCuentasBancarias(){
        return cuentaBancariaRepository.findAll();
    }

    @GetMapping("/cuentas/{id}")
    public CuentaBancaria obtenerCuentaBancaria(@PathVariable String id){
        return cuentaBancariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Cuenta %s no encontrada",id)));
    }

    @PostMapping("/cuentas")
    public CuentaBancariaResponseDto guardarCuenta(@RequestBody CuentaBancariaRequestDto cuentaBancariaRequestDto){
        return cuentaBancariaService.addCuenta(cuentaBancariaRequestDto);
    }

    @PutMapping("/cuentas/{id}")
    public CuentaBancaria actualizarCuenta(@PathVariable String id,@RequestBody CuentaBancaria cuentaBancaria){
        CuentaBancaria cuentaBancariaBBDD = cuentaBancariaRepository.findById(id).orElseThrow();
        cuentaBancariaBBDD.setBalance(cuentaBancaria.getBalance());
        cuentaBancariaBBDD.setFechaCreacion(LocalDate.now());
        cuentaBancariaBBDD.setTipoCuenta(cuentaBancaria.getTipoCuenta());
        cuentaBancariaBBDD.setDivisa(cuentaBancaria.getDivisa());
        return cuentaBancariaRepository.save(cuentaBancariaBBDD);
    }

    @DeleteMapping("/cuentas/{id}")
    public void eliminarCuenta(@PathVariable String id){
        cuentaBancariaRepository.deleteById(id);
    }
}
