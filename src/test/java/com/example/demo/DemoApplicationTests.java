package com.example.demo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue; // Wichtig!
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}
	//mein Unitest eingefügt
	@Test
    void my_simple_unit_test() {
        System.out.println("Das ist ein Unit Test!");
        assertTrue(true);
    }

}
