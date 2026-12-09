package com.sapient.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.sapient.springboot.config.CourseApiApp;

@SpringBootTest(classes = CourseApiApp.class, properties = {
		"spring.security.oauth2.client.registration.google.client-id=test-client-id",
		"spring.security.oauth2.client.registration.google.client-secret=test-client-secret"
})
class CourseApiAppTest {

	@Test
	void contextLoads() {
	}
}
