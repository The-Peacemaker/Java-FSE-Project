package com.example.spring_web_db.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping; 
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_web_db.bean.FlightBean;
import com.example.spring_web_db.dao.FlightDao;

@RestController
@RequestMapping("/flight")
public class FlightController {

	private final FlightDao fdao;

	// Constructor Injection (Autowired implicitly)
	FlightController(FlightDao fdao) {
		this.fdao = fdao;
	}

	// 1. CREATE: Insert a new flight record
	@PostMapping("/add") 
	public String meth1(@RequestBody FlightBean fb) { 
		fdao.save(fb);
		return "<h1>Record Inserted Successfully</h1>";
	}

	// 2. UPDATE: Modify an existing record in the table
	@PutMapping("/update")
	public String meth2(@RequestBody FlightBean fb) {
		// Verifies if the resource ID exists before attempting to save modifications
		if (fdao.existsById(fb.getFlightId())) {
			fdao.save(fb);
			return "<h1>Record Updated Successfully</h1>"; 
		}
		return "<h1>Update Failed: Record Not Found</h1>";
	}

	// 3. DELETE: Remove a flight by ID
	@DeleteMapping("/delete/{id}")
	public String meth3(@PathVariable("id") int flightid) {
		if (fdao.existsById(flightid)) {
			fdao.deleteById(flightid);
			return "<h1>Record Deleted Successfully</h1>";
		}
		return "<h1>Record Not Found, Delete Failed</h1>";
	}

	// 4. READ: Retrieve all flight table contents
	@GetMapping("/allflights")
	public List<FlightBean> meth4() {
		return fdao.findAll();
	}
	
	@GetMapping("/getflightid/{id}") // Added the missing '/' and switched to lowercase
	public FlightBean meth5(@PathVariable("id") int flightId) {
		Optional<FlightBean> opt = fdao.findById(flightId);
		if (opt.isPresent()) {
			return opt.get(); // Return the actual found data
		}
		return null; // Or return a new FlightBean() if you prefer an empty JSON object
	}
}
