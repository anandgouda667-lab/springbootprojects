package com.examples.springbootproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examples.springbootproject.model.User;
import com.examples.springbootproject.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public String createUser(@RequestBody User user) {
		userService.addUser(user);
		return "User Created Successfully";
	}

	@GetMapping
	public List<User> getUsers() {
		return userService.getAllUsers();
	}
}

