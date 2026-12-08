package com.denkitronik.clienteservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

// Usa un PostgreSQL desechable de Testcontainers: sin esto, @SpringBootTest
// se conectaría a la BD real (localhost:5432) y create-drop borraría sus tablas.
@SpringBootTest
@Testcontainers
class ClienteServiceApplicationTests {

	@Container
	@ServiceConnection
	static PostgreSQLContainer<?> postgres =
			new PostgreSQLContainer<>("postgres:16-alpine");

	@Test
	void contextLoads() {
	}

}
