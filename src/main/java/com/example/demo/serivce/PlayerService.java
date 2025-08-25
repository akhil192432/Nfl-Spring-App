package com.example.demo.serivce;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.NflPlayer;
import com.example.demo.Repository.PlayerRepositary;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepositary playerRepositary;

    public List<NflPlayer> getAllPlayers() {
        return playerRepositary.findAll();
    }

    public List<NflPlayer> getPlayersByYear(int year) {
        return playerRepositary.findByYear(year);
    }

    public List<NflPlayer> getPlayersByTeam(String team) {
        return playerRepositary.findByTeam(team);
    }

    public List<NflPlayer> getPlayersByPosition(String position) {
        return playerRepositary.findByPosition(position);
    }

    public List<NflPlayer> getPlayersByMatchId(int matchId) {
        return playerRepositary.findByMatch_MatchId(matchId);
    }

    public List<NflPlayer> getPlayersByTeamAndYear(String team, int year) {
        return playerRepositary.findByTeamAndYear(team, year);
    }

    public List<NflPlayer> getPlayersByPositionAndYear(String position, int year) {
        return playerRepositary.findByPositionAndYear(position, year);
    }

    public List<NflPlayer> getPlayersByTeamAndPosition(String team, String position) {
        return playerRepositary.findByTeamAndPosition(team, position);
    }

    public List<NflPlayer> getPlayersByTeamYearAndPosition(String team, int year, String position) {
        return playerRepositary.findByTeamAndYearAndPosition(team, year, position);
    }

    public List<NflPlayer> getPlayersWithTouchdownsMoreThan(int touchdowns) {
        return playerRepositary.findByTouchdownsGreaterThan(touchdowns);
    }

    public List<NflPlayer> getPlayersWithYardsMoreThan(int yards) {
        return playerRepositary.findByYardsGreaterThan(yards);
    }

    public List<NflPlayer> searchPlayersByName(String name) {
        return playerRepositary.findByPlayerNameContainingIgnoreCase(name);
    }

    public NflPlayer savePlayer(NflPlayer player) {
        return playerRepositary.save(player);
    }
    public List<NflPlayer> getPlayersByHomeTeam(String homeTeam) {
        return playerRepositary.findByMatch_HomeTeamIgnoreCase(homeTeam);
    }

    public List<NflPlayer> getPlayersByAwayTeam(String awayTeam) {
        return playerRepositary.findByMatch_AwayTeamIgnoreCase(awayTeam);
    }

    public List<NflPlayer> getPlayersByMatchDate(String date) {
        return playerRepositary.findByMatch_Date(date);
    }

    public List<NflPlayer> getPlayersByHomeTeamAndPosition(String homeTeam, String position) {
        return playerRepositary.findByMatch_HomeTeamIgnoreCaseAndPosition(homeTeam, position);
    }

    public List<NflPlayer> getPlayersByDateAndYards(String date, int yards) {
        return playerRepositary.findByMatch_DateAndYardsGreaterThan(date, yards);
    }

    
}



