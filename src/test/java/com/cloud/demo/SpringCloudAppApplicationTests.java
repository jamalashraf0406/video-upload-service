package com.cloud.demo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringCloudAppApplicationTests {

	@Test
	void contextLoads() {
        String name = null;
        Assertions.assertNull(name);
	}

}
