package com.example.demo.Controller;

import com.example.demo.Model.NflPlayer;
import com.example.demo.serivce.PlayerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    // ✅ Get all players
    @GetMapping
    public List<NflPlayer> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    // ✅ Get by year
    @GetMapping("/year/{year}")
    public List<NflPlayer> getPlayersByYear(@PathVariable int year) {
        return playerService.getPlayersByYear(year);
    }

    // ✅ Get by team
    @GetMapping("/team/{team}")
    public List<NflPlayer> getPlayersByTeam(@PathVariable String team) {
        return playerService.getPlayersByTeam(team);
    }

    // ✅ Get by position
    @GetMapping("/position/{position}")
    public List<NflPlayer> getPlayersByPosition(@PathVariable String position) {
        return playerService.getPlayersByPosition(position);
    }

    // ✅ Get by match ID
    @GetMapping("/match/{matchId}")
    public List<NflPlayer> getPlayersByMatchId(@PathVariable int matchId) {
        return playerService.getPlayersByMatchId(matchId);
    }

    // ✅ Get by team + year
    @GetMapping("/team/{team}/year/{year}")
    public List<NflPlayer> getPlayersByTeamAndYear(@PathVariable String team, @PathVariable int year) {
        return playerService.getPlayersByTeamAndYear(team, year);
    }

    // ✅ Get by position + year
    @GetMapping("/position/{position}/year/{year}")
    public List<NflPlayer> getPlayersByPositionAndYear(@PathVariable String position, @PathVariable int year) {
        return playerService.getPlayersByPositionAndYear(position, year);
    }

    // ✅ Get by team + position
    @GetMapping("/team/{team}/position/{position}")
    public List<NflPlayer> getPlayersByTeamAndPosition(@PathVariable String team, @PathVariable String position) {
        return playerService.getPlayersByTeamAndPosition(team, position);
    }

    // ✅ Get by team + year + position
    @GetMapping("/team/{team}/year/{year}/position/{position}")
    public List<NflPlayer> getPlayersByTeamYearAndPosition(@PathVariable String team, @PathVariable int year, @PathVariable String position) {
        return playerService.getPlayersByTeamYearAndPosition(team, year, position);
    }

    // ✅ Get by touchdowns > X
    @GetMapping("/touchdowns/{minTouchdowns}")
    public List<NflPlayer> getPlayersWithTouchdownsMoreThan(@PathVariable int minTouchdowns) {
        return playerService.getPlayersWithTouchdownsMoreThan(minTouchdowns);
    }

    // ✅ Get by yards > X
    @GetMapping("/yards/{minYards}")
    public List<NflPlayer> getPlayersWithYardsMoreThan(@PathVariable int minYards) {
        return playerService.getPlayersWithYardsMoreThan(minYards);
    }

    // ✅ Search by name (case insensitive)
    @GetMapping("/search")
    public List<NflPlayer> searchPlayersByName(@RequestParam String name) {
        return playerService.searchPlayersByName(name);
    }

    // ✅ Save new player
    @PostMapping
    public NflPlayer savePlayer(@RequestBody NflPlayer player) {
        return playerService.savePlayer(player);
    }
    
    
    // from here Its this methods are like calling from ipl table
    
    
    
    @GetMapping("/ipl/homeTeam/{homeTeam}")
    public List<NflPlayer> getPlayersByHomeTeam(@PathVariable String homeTeam) {
        return playerService.getPlayersByHomeTeam(homeTeam);
    }

    @GetMapping("/ipl/awayTeam/{awayTeam}")
    public List<NflPlayer> getPlayersByAwayTeam(@PathVariable String awayTeam) {
        return playerService.getPlayersByAwayTeam(awayTeam);
    }

    @GetMapping("/ipl/date/{date}")
    public List<NflPlayer> getPlayersByMatchDate(@PathVariable String date) {
        return playerService.getPlayersByMatchDate(date);
    }

    @GetMapping("/ipl/homeTeam/{homeTeam}/position/{position}")
    public List<NflPlayer> getPlayersByHomeTeamAndPosition(
            @PathVariable String homeTeam,
            @PathVariable String position) {
        return playerService.getPlayersByHomeTeamAndPosition(homeTeam, position);
    }

    @GetMapping("/ipl/date/{date}/yards/{yards}")
    public List<NflPlayer> getPlayersByDateAndYards(
            @PathVariable String date,
            @PathVariable int yards) {
        return playerService.getPlayersByDateAndYards(date, yards);
    }

    
}

