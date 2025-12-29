package com.restaurant.restaurant.service;

import java.util.List;

import com.restaurant.restaurant.dto.UserDto;

public interface UserService {

	//save
		UserDto saveUser(UserDto userDto);
		//update 
		public UserDto saveUser(UserDto userDto,String userId);
		//
		List<UserDto>getAll();
		
		List<UserDto>getUserByName(String name);
		List<UserDto>getUserByEmail(String email);
		
		UserDto getUserById(String userId);
		
		void deleteUser(String userId);
		
		
		List<UserDto> searchUserName(String keyword);
}
