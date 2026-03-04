package com.klu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Vehicle;

@RestController
@RequestMapping("/di")
public class MyController 
{
	@Autowired
	@Qualifier("bike") //to inject bean to v1 which is Reference of Vehicle 
	Vehicle v1;
	@Autowired
	@Qualifier("car")
	Vehicle c1;
	@GetMapping("/mybike")  //mybike is view name --microservice
	public String bike()  //method name 
	{
		return v1.start();
	}
	@GetMapping("/mycar") //mycar is view name --microservice
	public String car() //method name
	{
		return c1.start();
	}
	
}
