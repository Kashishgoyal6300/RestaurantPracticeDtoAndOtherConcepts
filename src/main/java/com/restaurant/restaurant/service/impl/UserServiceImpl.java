package com.restaurant.restaurant.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.restaurant.dto.UserDto;
import com.restaurant.restaurant.entity.UserEntity;
import com.restaurant.restaurant.exception.ResourceNotFoundException;
import com.restaurant.restaurant.repository.UserRepository;
import com.restaurant.restaurant.service.UserService;

import ch.qos.logback.core.joran.util.beans.BeanUtil;

@Service
public class  UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepo;
	
	@Override
	public UserDto saveUser(UserDto userDto) {
		userDto.setId(UUID.randomUUID().toString());
		//save the user to database
		
	UserEntity userEntity=DtoToEntity(userDto);
		UserEntity saved= userRepo. save(userEntity);
		return EntityToDto(saved);
	}
	

	@Override
	public UserDto updateUser(UserDto userDto, String userId) {
	    UserEntity existingUser = userRepo.findById(userId)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

	    BeanUtils.copyProperties(userDto, existingUser, "id"); // Avoid overwriting the ID
	    UserEntity updatedUser = userRepo.save(existingUser);
	    return EntityToDto(updatedUser);
	}

	@Override
	public List<UserDto> getAll() {
		List<UserEntity>users=userRepo.findAll();
		List<UserDto>userDtos=users.stream().map((user)->EntityToDto(user)).toList();
		return userDtos;
	}
	

	@Override
	public List<UserDto> getUserByName(String username) {
		return userRepo.findByName(username).stream().map((user)->EntityToDto(user)).toList();
	}

	@Override
	public UserDto getUserByEmail(String email) {
		UserEntity user=userRepo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException());
		return EntityToDto(user);
	}

	@Override
	public UserDto getUserById(String userId) {
	    UserEntity user = userRepo.findById(userId)
	        .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    return EntityToDto(user); // Replace with your actual mapping logic
	}

	@Override
	public void deleteUser(String userId) {
		UserEntity user = userRepo.findById(userId)
		        .orElseThrow(() -> new ResourceNotFoundException("User not found"));
		
		  userRepo.delete(user);
		
		
	}

	@Override
	public List<UserDto> searchUserName(String keyword) {
		// TODO Auto-generated method stub
		return null;
	}
	
	private UserEntity DtoToEntity(UserDto userDto) {
		//nya user bnay ge
		UserEntity userEntity=new UserEntity();
		BeanUtils.copyProperties(userDto, userEntity);
		
		//or ek -ek krka
		//userEntity.setId(userDto.getId());
		
		return userEntity;
	
	}
	
	private UserDto EntityToDto(UserEntity userEntity) {
		UserDto userDto=new UserDto();
		BeanUtils.copyProperties(userEntity, userDto);
		return userDto;
	}
	
}
