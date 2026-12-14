package com.stacksimplify.restservices.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserExistsException;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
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
    // Implement http status code for exception handling in createUser method
    @PostMapping("/createUser")
	public ResponseEntity <Void> createUser(@RequestBody User user, UriComponentsBuilder builder){	
    	System.out.println("Inside createUser controller");
    	System.out.println("Incoming Username =" + user.getUsername());
    	try {
    		userService.createUser(user);
    		HttpHeaders headers = new HttpHeaders();
			headers.setLocation(builder.path("/getAllUsers/{id}").buildAndExpand(user.getId()).toUri());
			return new ResponseEntity<Void>(headers, HttpStatus.CREATED);
		} catch (UserExistsException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());	
    		
    	}
	}

	// get user by id method
    @GetMapping("/getAllUsers/{id}")
	public Optional<User> getUserById(@PathVariable("id") Long id) {
    	try {
		return userService.getUserById(id);
    	}
		catch (UserNotFoundException ex) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
		}
	}
    
    // update user by id method
    @PutMapping("/updateUserById/{id}")
	public User updateUserById(@PathVariable("id") Long id, @RequestBody User user){
    	try {
		return userService.updtaeUserById(id, user);
    }
    catch (UserNotFoundException ex) {
    	throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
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
