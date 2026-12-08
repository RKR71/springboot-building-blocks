package com.stacksimplify.restservices.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

// Controller
@RestController
public class HelloWorldController {
	
	// method
	// URI - /helloWorld
	// GET
//	@RequestMapping(method = RequestMethod.GET, path = "/helloWorld")
	@GetMapping ("/helloWorld")
	public String helloWorld() {
		return "Hello world!";
	}
	
	@GetMapping("/getUserInfo")
	public UserDetails getUserInfo() {
		return new UserDetails("Pawan", "Kalyan", "Hyderabad");
	}
	
	

}
