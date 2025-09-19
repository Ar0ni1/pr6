package com.footballapp.service;

import com.footballapp.model.Transfer;
import com.footballapp.repository.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransferService {
    @Autowired
    private TransferRepository transferRepository;

    public List<Transfer> getAllTransfers() {
        return transferRepository.findAll();
    }

    public Optional<Transfer> getTransferById(Long id) {
        return transferRepository.findById(id);
    }

    public List<Transfer> getTransfersByPlayerId(Long playerId) {
        return transferRepository.findByPlayerId(playerId);
    }

    public List<Transfer> getTransfersByTeamId(Long teamId) {
        return transferRepository.findByFromTeamIdOrToTeamId(teamId, teamId);
    }

    public Transfer saveTransfer(Transfer transfer) {
        return transferRepository.save(transfer);
    }

    public void deleteTransfer(Long id) {
        transferRepository.deleteById(id);
    }
}