package com.restaurant.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.restaurant.dto.UserDto;
import com.restaurant.restaurant.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
		
	@Autowired
	private UserService userService;
	
	//create user
	@PostMapping
	public ResponseEntity<UserDto>create(@RequestBody UserDto userDto){
		UserDto userDtoResult= userService.saveUser(userDto);
		return new  ResponseEntity<>(userDtoResult,HttpStatus.CREATED);
	}
	
	//get all users
	@GetMapping
	public ResponseEntity<List<UserDto>>findAll(){
		return ResponseEntity.ok(userService.getAll());
	}
	
	//get userBy id
	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> findById(@PathVariable("userId") String id){
		return ResponseEntity.ok(userService.getUserById(id));
		
	}
	
	
	
}
