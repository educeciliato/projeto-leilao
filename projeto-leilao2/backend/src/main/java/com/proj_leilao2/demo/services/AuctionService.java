package com.proj_leilao2.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.User;
import com.proj_leilao2.demo.entities.enums.AuctionStatus;
import com.proj_leilao2.demo.repositories.AuctionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AuctionService {

    @Autowired
    private AuctionRepository auctionRepository;

    public Auction createAuction(Auction auction) {
        validateAuctionDates(auction);
        auction.setCreatedAt(LocalDateTime.now());
        auction.setStatus(AuctionStatus.PENDING);
        return auctionRepository.save(auction);
    }

    public Auction updateAuction(Long id, Auction updatedAuction) {
        Auction auction = findById(id);

        if (auction.getStatus() == AuctionStatus.ACTIVE) {
            throw new RuntimeException("Não é possível alterar leilão ativo");
        }

        auction.setTitle(updatedAuction.getTitle());
        auction.setDescription(updatedAuction.getDescription());
        auction.setStartDate(updatedAuction.getStartDate());
        auction.setEndDate(updatedAuction.getEndDate());
        auction.setMinimumBid(updatedAuction.getMinimumBid());
        auction.setUpdatedAt(LocalDateTime.now());

        validateAuctionDates(auction);
        return auctionRepository.save(auction);
    }

    public Auction findById(Long id) {
        return auctionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leilão não encontrado"));
    }

    public List<Auction> findAll() {
        return auctionRepository.findAll();
    }

    public List<Auction> findActiveAuctions() {
        return auctionRepository.findActiveAuctions(LocalDateTime.now());
    }

    public List<Auction> findByStatus(AuctionStatus status) {
        return auctionRepository.findByStatus(status);
    }

    public List<Auction> findBySeller(User seller) {
        return auctionRepository.findBySeller(seller);
    }

    public void startAuction(Long id) {
        Auction auction = findById(id);

        if (auction.getStatus() != AuctionStatus.PENDING) {
            throw new RuntimeException("Leilão já foi iniciado ou finalizado");
        }

        if (auction.getStartDate().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("Ainda não é hora de iniciar o leilão");
        }

        auction.setStatus(AuctionStatus.ACTIVE);
        auction.setUpdatedAt(LocalDateTime.now());
        auctionRepository.save(auction);
    }

    public void finishAuction(Long id, User winner) {
        Auction auction = findById(id);

        if (auction.getStatus() != AuctionStatus.ACTIVE) {
            throw new RuntimeException("Leilão não está ativo");
        }

        auction.setStatus(AuctionStatus.FINISHED);
        auction.setWinner(winner);
        auction.setUpdatedAt(LocalDateTime.now());
        auctionRepository.save(auction);
    }

    public void cancelAuction(Long id) {
        Auction auction = findById(id);

        if (auction.getStatus() == AuctionStatus.FINISHED) {
            throw new RuntimeException("Não é possível cancelar leilão finalizado");
        }

        auction.setStatus(AuctionStatus.CANCELLED);
        auction.setUpdatedAt(LocalDateTime.now());
        auctionRepository.save(auction);
    }

    private void validateAuctionDates(Auction auction) {
        LocalDateTime now = LocalDateTime.now();

        if (auction.getStartDate().isBefore(now)) {
            throw new RuntimeException("Data de início deve ser futura");
        }

        if (auction.getEndDate().isBefore(auction.getStartDate())) {
            throw new RuntimeException("Data de fim deve ser posterior à data de início");
        }

        if (auction.getStartDate().plusHours(1).isAfter(auction.getEndDate())) {
            throw new RuntimeException("Leilão deve ter duração mínima de 1 hora");
        }
    }

    @Transactional
    public void processExpiredAuctions() {
        List<Auction> expiredAuctions = auctionRepository.findExpiredAuctions(LocalDateTime.now());

        for (Auction auction : expiredAuctions) {
            auction.setStatus(AuctionStatus.FINISHED);
            auction.setUpdatedAt(LocalDateTime.now());
            auctionRepository.save(auction);
        }
    }
}