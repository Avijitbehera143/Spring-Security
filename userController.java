package com.learn.controllers;

import com.learn.models.User;
import com.learn.services.UserService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class userController {
	
	@Autowired
	private UserService userService;
	
	//ALL USER
	
	@GetMapping("/")
	public List<User> getUsers()
	{
		return this.userService.getAllUser();
	}
	
	//RETURN SINGLE USER
	
	@GetMapping("/{username}")
	public User getUser( @PathVariable("username") String username)
	{
		return this.userService.getUser(username);
	}
	
	@PostMapping("/")
	public User add(@RequestBody User user)
	{
		return this.userService.addUser(user);
	}

}
