package com.rays.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import com.rays.dto.UserDTO;
import com.rays.service.UserService;

@Component("testUser")
public class TestUserService {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		TestUserService test = context.getBean("testUser", TestUserService.class);

		// test.testAdd();
		test.testFindByPk();

	}

	public void testAdd() {

		UserDTO dto = new UserDTO();
		dto.setId(4);
		dto.setFirstName("Kamlesh");
		dto.setLastName("Kumar");
		dto.setLogin("kammu@gmail.com");
		dto.setPassword("pass123");

		userService.add(dto);

	}

	public void testUpdate() {

	}

	public void testDelete() {

	}

	public void testFindByPk() {
		UserDTO dto = userService.findbyPk(3);
		System.out.println(dto.getId());
		System.out.println(dto.getFirstName());
		System.out.println(dto.getLastName());
		System.out.println(dto.getLogin());
		System.out.println(dto.getPassword());
	}

}
