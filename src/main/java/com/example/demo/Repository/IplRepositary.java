package com.example.demo.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.demo.Model.Ipl;

@Repository
public interface IplRepositary  extends JpaRepository<Ipl,Integer> {
	 List<Ipl> findByHomeTeamIgnoreCase(String homeTeam);
	    List<Ipl> findByAwayTeamIgnoreCase(String awayTeam);
	    List<Ipl> findByDate(String date);
	    List<Ipl> findByHomeTeamIgnoreCaseAndDate(String homeTeam, String date);
}
