package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "nfl_players")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NflPlayer {

    @Id
    
    private Long playerId;
    

    private String playerName;
    
    private String team;
    private String position;
    private int year;
    private int gamesPlayed;
    private int touchdowns;
    private int yards;
    private double averageYardsPerGame;
    private double touchdownRate;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "match_id", referencedColumnName = "match_id")
    private Ipl match; 
}
