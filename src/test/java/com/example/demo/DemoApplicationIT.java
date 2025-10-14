package com.example.demo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue; // Wichtig!
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationIT {

	@Test
	void contextLoads() {
	}
	//mein Integrationstest eingefügt
	@Test
void my_simple_integration_test() {
    System.out.println("Das ist ein Integration Test!");
    assertTrue(true);
}

}
