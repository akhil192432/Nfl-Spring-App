package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Ipl;
import com.example.demo.serivce.IplServices;

@RestController
@RequestMapping("/api")
public class IplController {
	
	IplServices iplServices;
	@Autowired
	public  IplController(IplServices ip){
		this.iplServices=ip;
	}

	@PostMapping("/create")
	public ResponseEntity<Ipl> Create(@RequestBody Ipl i){
		return  new ResponseEntity<>(iplServices.createTeam(i),HttpStatus.CREATED);
	}
	
	@GetMapping("/allrecords")
	public List<Ipl> getall(){
		return iplServices.getAll();
	}
	@GetMapping("/byid/{id}")
	public Ipl  getbyid(@PathVariable int id){
		return iplServices.getById(id);
		
	}	
	  @GetMapping("/search")
	    public List<Ipl> searchMatches(
	            @RequestParam(required = false) String homeTeam,
	            @RequestParam(required = false) String awayTeam,
	            @RequestParam(required = false) String date) {

	        if (homeTeam != null && date != null) {
	            return iplServices.searchByHomeTeamAndDate(homeTeam, date);
	        } else if (homeTeam != null) {
	            return iplServices.searchByHomeTeam(homeTeam);
	        } else if (awayTeam != null) {
	            return iplServices.searchByAwayTeam(awayTeam);
	        } else if (date != null) {
	            return iplServices.searchByDate(date);
	        } else {
	            return iplServices.getAll();
	        }
	  }
		
		
	
	
	@PutMapping("/update/{id}")
	public Ipl update(@RequestBody Ipl i,@PathVariable int id) {
		return iplServices.updateTeam(i,id);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteteam(@PathVariable int id){
		iplServices.deleteTeam(id);
		return new ResponseEntity<>("Suceess",HttpStatus.ACCEPTED);
	}
}
