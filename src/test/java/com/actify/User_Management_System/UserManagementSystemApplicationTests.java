package com.actify.User_Management_System;

import com.actify.User_Management_System.Entity.Role;
import com.actify.User_Management_System.Repository.RoleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:usermanagement;DB_CLOSE_DELAY=-1",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop"
})
class UserManagementSystemApplicationTests {

	@Autowired
	private RoleRepository roleRepository;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void roleQueriesUseRoleField() {
		roleRepository.save(new Role("ROLE_TEST_ONE"));
		roleRepository.save(new Role("ROLE_TEST_TWO"));

		assertEquals("ROLE_TEST_ONE", roleRepository.findByRole("ROLE_TEST_ONE").orElseThrow().getRole());
		assertTrue(roleRepository.findByRole("ROLE_MISSING").isEmpty());
		Set<Role> roles = roleRepository.findAllByRoleIn(Set.of("ROLE_TEST_ONE", "ROLE_TEST_TWO", "ROLE_MISSING"));
		assertEquals(Set.of("ROLE_TEST_ONE", "ROLE_TEST_TWO"),
				roles.stream().map(Role::getRole).collect(java.util.stream.Collectors.toSet()));
	}

}
