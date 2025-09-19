package com.footballapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transfers")
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Дата трансфера обязательна")
    private LocalDate transferDate;

    private BigDecimal transferFee;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne
    @JoinColumn(name = "from_team_id")
    private Team fromTeam;

    @ManyToOne
    @JoinColumn(name = "to_team_id")
    private Team toTeam;

    public Transfer() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getTransferDate() { return transferDate; }
    public void setTransferDate(LocalDate transferDate) { this.transferDate = transferDate; }
    public BigDecimal getTransferFee() { return transferFee; }
    public void setTransferFee(BigDecimal transferFee) { this.transferFee = transferFee; }
    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }
    public Team getFromTeam() { return fromTeam; }
    public void setFromTeam(Team fromTeam) { this.fromTeam = fromTeam; }
    public Team getToTeam() { return toTeam; }
    public void setToTeam(Team toTeam) { this.toTeam = toTeam; }
}