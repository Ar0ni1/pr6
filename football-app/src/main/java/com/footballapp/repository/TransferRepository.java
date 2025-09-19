package com.footballapp.repository;

import com.footballapp.model.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findByPlayerId(Long playerId);
    List<Transfer> findByFromTeamIdOrToTeamId(Long fromTeamId, Long toTeamId);
}