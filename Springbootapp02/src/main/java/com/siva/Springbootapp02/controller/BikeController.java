package com.siva.Springbootapp02.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siva.Springbootapp02.model.Bike;

//@Responsebody:Annotation that indicates a method return value should be bound to the web response body.
//Supported for annotated handler methods.

//@Controller:Indicates that an annotated class is a "Controller"
//(for example, a web controller).

//@RestController:A convenience annotation that is itself annotated with @Controller and @ResponseBody.

@RestController
public class BikeController {

	// RestEnd-point http://localhost:8888/getcarinfo
	@GetMapping("/getcarinfo")
	Bike getCarInfo() {

		Bike b = new Bike("Enfield", "Royal", 200000.00);
		return b;
	}

	
	@GetMapping("/getAllBikes")
	List<Bike> getAllBikes() {

		List<Bike> list = new ArrayList<>();

		Bike b1 = new Bike("Enfield", "Royal", 200000.00);
		Bike b2 = new Bike("pl150", "pulsur", 250000.00);

		Bike b3 = new Bike("ktm", "ktm5", 300000.00);
		Bike b4 = new Bike("shine", "gt", 3500000.00);
		
		list.add(b1);
		list.add(b2);
		list.add(b3);
		list.add(b4);

		return list;

	}

}
