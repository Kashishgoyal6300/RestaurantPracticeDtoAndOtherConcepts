package com.restaurant.restaurant.entity;

import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantEntity {
	
	
	@Id
	private String id;
	private String name;
	private String address;
	private LocalTime openTime;
	private LocalTime closeTime;
	
	private Boolean open=true;
	
	
	@ManyToOne
	private UserEntity user;
}



