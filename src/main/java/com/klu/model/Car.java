package com.klu.model;

import org.springframework.stereotype.Component;

@Component("car")
public class Car implements Vehicle
{

	@Override
	public String start() 
	{
		
		return move();
	}

	@Override
	public String move() {
		
		return "i am happy to drive my new car";
	}
	
}
