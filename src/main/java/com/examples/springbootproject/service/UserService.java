package com.examples.springbootproject.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.examples.springbootproject.model.User;

@Service
public class UserService {

	private final List<User> users = new ArrayList<>();

	public void addUser(User user) {
		users.add(user);
	}

	public List<User> getAllUsers(){
		return users;
	}

}


