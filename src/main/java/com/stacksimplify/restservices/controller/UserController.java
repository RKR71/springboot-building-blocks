package com.stacksimplify.restservices.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.services.UserService;


@RestController
public class UserController {
	
	@Autowired	
	private UserService userService;
	
	// get all users method
    @GetMapping("/getAllUsers")
	//@RequestMapping(value="/getAllusers", method=RequestMethod.GET)
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}
	
    // create user method
    // @RequestMapping(value="/createUser", method=RequestMethod.POST)
    @PostMapping("/createUser")
	public User createUser(@RequestBody User user) {
		return userService.createUser(user);
	}

	// get user by id method
    @GetMapping("/getAllUsers/{id}")
	public Optional<User> getUserById(@PathVariable("id") Long id) {
		return userService.getUserById(id);
	}
    
    // update user by id method
    @PutMapping("/updateUserById/{id}")
	public User updateUserById(@PathVariable("id") Long id, @RequestBody User user) {
		return userService.updtaeUserById(id, user);
	}
    
    // delete user by id method
   // @RequestMapping(value="/deleteUserById/{id}", method=RequestMethod.DELETE)
    @DeleteMapping("/deleteUserById/{id}")
    public void deleteUserById(@PathVariable("id") Long id) {
          userService.deleteUserById(id);
    }
    
    // get user by username method
    @GetMapping("/getUserByUsername/{username}")
	public User getUserByUsername(@PathVariable("username") String username) {
		return userService.getUserByUsername(username);
	}
    
}
