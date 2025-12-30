package com.restaurant.restaurant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.restaurant.dto.UserDto;
import com.restaurant.restaurant.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, String> {
	List<UserEntity>findByName(String name);
	Optional<UserEntity>findByEmail(String email);
}
