package com.restaurant.restaurant.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restaurant.restaurant.dto.UserDto;
import com.restaurant.restaurant.entity.UserEntity;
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
		UserEntity saved= userRepo.save(userEntity);
		return EntityToDto(saved);
	}

	@Override
	public UserDto saveUser(UserDto userDto, String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getUserByName(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getUserByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserById(String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(String userId) {
		// TODO Auto-generated method stub
		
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
