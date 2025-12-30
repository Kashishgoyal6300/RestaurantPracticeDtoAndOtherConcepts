package com.restaurant.restaurant.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
	//id,name ,email,password,address,phoneno,role,isavailable created Date;
	@Id
	private String id;
	private String name;
	
	@Column(unique=true)
	private String email;
	private String password;
	private String address;
	private String phoneNo;
	@Enumerated(EnumType.STRING)
	private Role role;      //admin,customer,deliveryboy
	private boolean isAvailable=true; //applicable for delivery boy
	private LocalDate createdDate;
	
}