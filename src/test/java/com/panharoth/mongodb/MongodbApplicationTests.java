package com.panharoth.mongodb;

import com.panharoth.mongodb.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MongodbApplicationTests {

	@Autowired
	private UserRepository userRepository;

    @Test
	void testFindUserByFilterName_Query() {
		System.out.println(userRepository.filterByName("Ervin Howell"));
	}

	@Test
	void testFindUserByFilter() {
		System.out.println(userRepository.filter("Kandal", 20));
	}
}
