package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserExistsException;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
import com.stacksimplify.restservices.repositories.UserRepository;

// Service class for User-related business logic.

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;

	// Constructor injection of UserRepository.
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	// Business logic methods for User entity can be added here.
	// get all users method
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
	
	// create user method
	public User createUser(User user) throws UserExistsException {
		
		// Check if the user with the same user name not exists
		User existingUser = userRepository.findByUsername(user.getUsername().trim());
		System.out.println("Incoming Username = " + user.getUsername());
		System.out.println("Existing User = " + existingUser);
		// Check if the user with the same user name already exists
		if (existingUser != null) {
			throw new UserExistsException("User with username '" + user.getUsername() + "' already exists.");
		}
		
        return userRepository.save(user);		
	}
	
    // get user by id method
	public Optional<User> getUserById(Long id) throws UserNotFoundException {
		Optional<User> user = userRepository.findById(id);
		if (!user.isPresent()) {
			throw new UserNotFoundException("User not found with id: " + id);
		}	
		return user;
	}
	
	//update user by id method
	public User updtaeUserById(Long id, User user)  throws UserNotFoundException {
		Optional<User> existingUser = userRepository.findById(id);
		if (!existingUser.isPresent()) {
			throw new UserNotFoundException("User not found with id: " + id+ " please check the id and try again");
		}
		user.setId(id);
		return userRepository.save(user);		
	}
	
	// get user by username method
	public User getUserByUsername(String username) {
		return userRepository.findByUsername(username);
	}
	
	// delete user by id method
	public void deleteUserById(Long id) {
		Optional<User> optionalUser = userRepository.findById(id);
		if (optionalUser.isPresent()) {
			userRepository.deleteById(id);
		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id: " + id);
		}
	}

}
