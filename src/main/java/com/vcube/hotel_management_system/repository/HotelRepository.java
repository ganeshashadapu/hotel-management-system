package com.vcube.hotel_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.hotel_management_system.model.Customer;


public interface HotelRepository extends JpaRepository<Customer, Integer> {

}
