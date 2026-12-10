package com.example.fittrack;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:fittrack_test;DATABASE_TO_LOWER=TRUE")
@AutoConfigureMockMvc
class FittrackApplicationTests {

	@Test
	void contextLoads() {
	}

	@ParameterizedTest
	@CsvSource({
			"0@gmail.com, FAKE_PASSWORD",
			"10@gmail.com, FAKE_PASSWORD",
			"admin@gmail.com, ADMIN_PASSWORD"
	})
	void generatedPersonCanLogIn(String email, String password, @Autowired MockMvc mvc) throws Exception {
		mvc.perform(formLogin().user(email).password(password))
				.andExpect(redirectedUrl("/profile"));
	}

}
