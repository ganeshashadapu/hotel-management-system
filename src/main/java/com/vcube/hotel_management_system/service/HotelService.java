package com.vcube.hotel_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.hotel_management_system.model.Customer;
import com.vcube.hotel_management_system.repository.HotelRepository;

@Service
public class HotelService {

	private final HotelRepository hotelrepository;

	@Autowired
	public HotelService(HotelRepository hotelrepository) {
		this.hotelrepository = hotelrepository;
	}
	
	public Customer insertCustomer(Customer customer ) {
		return hotelrepository.save(customer);
	
	}
	  public Customer getCustomerById(int id) {
	        return hotelrepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found"));
	    }
	  public Customer deleteCustomerById(int id) {
		  return hotelrepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Customer not found"));
		  
	  }
	  public List<Customer> getAllCustomers(Customer customer){
		return hotelrepository.findAll();

	  }
	 
}
