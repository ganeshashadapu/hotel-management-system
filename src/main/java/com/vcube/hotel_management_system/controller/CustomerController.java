package com.vcube.hotel_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.hotel_management_system.model.Customer;
import com.vcube.hotel_management_system.service.HotelService;

@RestController

public class CustomerController {

	HotelService hotelService;

	@Autowired
	public CustomerController(HotelService hotelService) {
		this.hotelService = hotelService;
	}

	@PostMapping("/CreateCustomer")
	@ResponseStatus(code = HttpStatus.CREATED)
	public String addcustomer(@RequestBody Customer customer) {
		hotelService.insertCustomer(customer);
		return "Customer added";

	}

	@GetMapping("/{id}/getCustomer")
	@ResponseStatus(code = HttpStatus.OK)
	public String getCustomer(@PathVariable int id) {
		hotelService.getCustomerById(id);
		return "Sucefully get Customer";
	}

	@DeleteMapping("{id}/deleteCustomer")
	@ResponseStatus(code = HttpStatus.ACCEPTED)
	public String deleteCustomer(@PathVariable int id) {
		hotelService.deleteCustomerById(id);
		return "Customer Deleted Sucefully";
	}

	@GetMapping("getAllCustomers")
	public List<Customer> getAllCustomers(Customer customer) {
		return hotelService.getAllCustomers(customer);

	}

}
