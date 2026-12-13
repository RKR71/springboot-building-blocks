package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.stacksimplify.restservices.entities.User;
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
	public User createUser(User user) {
        return userRepository.save(user);		
	}
	
    // get user by id method
	public Optional<User> getUserById(Long id) {
		Optional<User> user = userRepository.findById(id);
		return user;
	}
	
	//update user by id method
	public User updtaeUserById(Long id, User user) {
		user.setId(id);
		return userRepository.save(user);		
	}
	
	// get user by username method
	public User getUserByUsername(String username) {
		return userRepository.findByUsername(username);
	}
	
	
//	public User updateUserById(Long id, User user) {
//		Optional<User> existingUser = userRepository.findById(id);
//		if (existingUser.isPresent()) {
//			User updatedUser = existingUser.get();
//			updatedUser.setFirstName(user.getFirstName());
//			updatedUser.setLastName(user.getLastName());
//			updatedUser.setEmail(user.getEmail());
//			return userRepository.save(updatedUser);
//		} else {
//			return null; // or throw an exception
//		}
//	}
	
	// delete user by id method
	public void deleteUserById(Long id) {
		if (userRepository.existsById(id)) {
			userRepository.deleteById(id);
		} else {
			throw new RuntimeException("User not found with id: " + id);
		}
	}

}
