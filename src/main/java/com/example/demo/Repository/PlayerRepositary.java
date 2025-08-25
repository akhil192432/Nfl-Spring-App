package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.NflPlayer;

@Repository
public interface PlayerRepositary extends JpaRepository<NflPlayer, Long> {

    // Find by exact year
    List<NflPlayer> findByYear(int year);

    // Find by team name
    List<NflPlayer> findByTeam(String team);

    // Find by position
    List<NflPlayer> findByPosition(String position);

    // Find players by matchId (via relationship)
    List<NflPlayer> findByMatch_MatchId(int matchId);

    // Combine filters: team + year
    List<NflPlayer> findByTeamAndYear(String team, int year);

    // Combine filters: position + year
    List<NflPlayer> findByPositionAndYear(String position, int year);

    // Combine filters: team + position
    List<NflPlayer> findByTeamAndPosition(String team, String position);

    // Combine filters: team + year + position
    List<NflPlayer> findByTeamAndYearAndPosition(String team, int year, String position);

    // Find by touchdowns greater than given value
    List<NflPlayer> findByTouchdownsGreaterThan(int touchdowns);

    // Find by yards greater than given value
    List<NflPlayer> findByYardsGreaterThan(int yards);

    // Custom search: players whose name contains substring
    List<NflPlayer> findByPlayerNameContainingIgnoreCase(String name);
    
    
    
 // Example in PlayerRepositary
    List<NflPlayer> findByMatch_HomeTeamIgnoreCase(String homeTeam);

    List<NflPlayer> findByMatch_AwayTeamIgnoreCase(String awayTeam);

    List<NflPlayer> findByMatch_Date(String date);

    List<NflPlayer> findByMatch_HomeTeamIgnoreCaseAndPosition(String homeTeam, String position);

    List<NflPlayer> findByMatch_DateAndYardsGreaterThan(String date, int yards);

    
}
