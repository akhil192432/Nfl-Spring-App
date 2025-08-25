package com.example.demo.Model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Ipl {

	@Id
    @Column(name = "match_id", nullable = false, unique = true)
    private Integer matchId;

    @Column(name = "date")
    private String date;

    @Column(name = "home_team")
    private String homeTeam;

    @Column(name = "away_team")
    private String awayTeam;

    @Column(name = "home_goals")
    private Integer homeGoals;

    @Column(name = "away_goals")
    private Integer awayGoals;

    @Column(name = "yellow_cards_home")
    private Integer yellowCardsHome; 

    @Column(name = "yellow_cards_away")
    private Integer yellowCardsAway;

    @Column(name = "red_cards_home")
    private Integer redCardsHome;

    @Column(name = "red_cards_away")
    private Integer redCardsAway;

    @Column(name = "stadium")
    private String stadium;
    @OneToMany(mappedBy = "match", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NflPlayer> players;


}
