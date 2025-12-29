package com.restaurant.restaurant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.restaurant.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, String> {

}
