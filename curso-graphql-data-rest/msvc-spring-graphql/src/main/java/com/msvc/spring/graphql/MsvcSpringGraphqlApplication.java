package com.msvc.spring.graphql;

import com.msvc.spring.graphql.model.entities.Cliente;
import com.msvc.spring.graphql.model.entities.CuentaBancaria;
import com.msvc.spring.graphql.model.enums.TipoCuenta;
import com.msvc.spring.graphql.repositories.ClienteRepository;
import com.msvc.spring.graphql.repositories.CuentaBancariaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class MsvcSpringGraphqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcSpringGraphqlApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CuentaBancariaRepository cuentaBancariaRepository, ClienteRepository clienteRepository){
		return args -> {
			Stream.of("Christian","Raul","Biaggio","Julen").forEach(c -> {
				Cliente cliente = Cliente.builder()
						.nombre(c)
						.build();
				clienteRepository.save(cliente);
			});

			clienteRepository.findAll().forEach(cliente -> {
				for (int i = 0;i < 10;i++){
					CuentaBancaria cuentaBancaria = CuentaBancaria.builder()
							.id(UUID.randomUUID().toString())
							.tipoCuenta(Math.random() > 0.5 ? TipoCuenta.CUENTA_CORRIENTE : TipoCuenta.CUENTA_AHORRO)
							.balance(10000 + Math.random() * 900000)
							.fechaCreacion(LocalDate.now())
							.divisa("USD")
							.cliente(cliente)
							.build();
					cuentaBancariaRepository.save(cuentaBancaria);
				}
			});
		};
	}
}
