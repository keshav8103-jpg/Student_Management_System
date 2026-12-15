package com.example.studentmanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class StudentmanagementApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test 
	void testAddition()
	{
		int expected = 10;
		int actual= 10;

		assertEquals(expected, actual);
	}

	@Test
	void testNotEqual()
	{
		int expected = 10;
		int actual= 20;

		assertNotEquals(expected, actual);
	}

	@Test
	void testTrue()
	{
		int age=25;

		assertTrue(age > 18);
	}

	@Test
	void testFalse()
	{
		int age = 15;

		assertFalse(age > 18);
	}

}
