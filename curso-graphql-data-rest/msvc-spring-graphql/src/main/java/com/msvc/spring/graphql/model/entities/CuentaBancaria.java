package com.msvc.spring.graphql.model.entities;

import com.msvc.spring.graphql.model.enums.TipoCuenta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CuentaBancaria {

    @Id
    private String id;

    private LocalDate fechaCreacion;

    private double balance;

    private String divisa;

    @Enumerated(EnumType.STRING)
    private TipoCuenta tipoCuenta;

    @ManyToOne
    private Cliente cliente;

}
