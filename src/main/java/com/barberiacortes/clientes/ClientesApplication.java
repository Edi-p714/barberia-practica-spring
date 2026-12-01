package com.barberiacortes.clientes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Punto de entrada del módulo de clientes.
 * Generada por Spring Initializr; se le agrega el cifrador de contraseñas.
 */
@SpringBootApplication
public class ClientesApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientesApplication.class, args);
	}

		/**
	 * Registra BCrypt como componente de Spring para que el servicio
	 * lo reciba por inyección de dependencias con @Autowired.
	 */
		@Bean
		public PasswordEncoder passwordEncoder() {
			return new BCryptPasswordEncoder();
		}

}
