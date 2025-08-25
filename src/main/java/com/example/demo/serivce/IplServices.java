package com.example.demo.serivce;
import java.util.Optional;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Ipl;
import com.example.demo.Repository.IplRepositary;

import jakarta.persistence.EntityNotFoundException;

@Service
public class IplServices {
	
	
  private final IplRepositary iplRepositary;
  //@Autowired here we dont need auto wired beacause  only on constructor 
  
	public IplServices(IplRepositary iplRepositary) {
		this.iplRepositary=iplRepositary;
	}
	
	  
	public List<Ipl> searchByHomeTeam(String homeTeam) {
        return iplRepositary.findByHomeTeamIgnoreCase(homeTeam);
    }

    public List<Ipl> searchByAwayTeam(String awayTeam) {
        return iplRepositary.findByAwayTeamIgnoreCase(awayTeam);
    }

    public List<Ipl> searchByDate(String date) {
        return iplRepositary.findByDate(date);
    }

    public List<Ipl> searchByHomeTeamAndDate(String homeTeam, String date) {
        return iplRepositary.findByHomeTeamIgnoreCaseAndDate(homeTeam, date);
    }
	
	
	public List<Ipl> getAll(){
		return iplRepositary.findAll();
	}
	 
	
	
	public Ipl getById(int id){
		return iplRepositary.findById(id).orElseThrow(() -> new EntityNotFoundException("Match with ID " + id + " not found")); 
	
	   }
	
	
	// Put function 
	public Ipl createTeam(Ipl i){
		return iplRepositary.save(i);
	}
	
	
	//update function:
	public  Ipl updateTeam(Ipl i,int id) {
		Optional<Ipl>  am= iplRepositary.findById(id); 
		if(am.isPresent()) {
			  Ipl pm= am.get();
			  pm.setDate(i.getDate());
			  pm.setHomeTeam(i.getHomeTeam());
			  pm.setAwayTeam(i.getAwayTeam());
			  pm.setHomeGoals(i.getHomeGoals());
			  pm.setAwayGoals(i.getAwayGoals());
			  pm.setYellowCardsHome(i.getYellowCardsHome());
			  pm.setYellowCardsAway(i.getYellowCardsAway());
			  pm.setRedCardsHome(i.getRedCardsHome());
			  pm.setRedCardsAway(i.getRedCardsAway());
			  pm.setStadium(i.getStadium());

			  return iplRepositary.save(pm);
		}
	
			else {
		        // Optionally, throw an exception or return null
		        throw new EntityNotFoundException("Match with ID " + id + " not found");
		}
	}
	
	
	
	public void deleteTeam(int id) {
		  iplRepositary.findById(id).orElseThrow(() -> new EntityNotFoundException("Match with ID " + id + " not found")); 
		 iplRepositary.deleteById(id);
		}
	}

