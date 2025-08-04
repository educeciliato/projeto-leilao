package com.proj_leilao2.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.Bid;
import com.proj_leilao2.demo.entities.User;
import com.proj_leilao2.demo.entities.enums.AuctionStatus;
import com.proj_leilao2.demo.repositories.BidRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BidService {

    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private AuctionService auctionService;

    public Bid placeBid(Long auctionId, User bidder, BigDecimal amount) {
        Auction auction = auctionService.findById(auctionId);

        validateBid(auction, bidder, amount);

        // Marcar lance anterior como não vencedor
        Optional<Bid> currentHighestBid = bidRepository.findHighestBidByAuction(auction);
        currentHighestBid.ifPresent(bid -> {
            bid.setIsWinning(false);
            bidRepository.save(bid);
        });

        // Criar novo lance
        Bid bid = new Bid(amount, auction, bidder);
        bid.setIsWinning(true);
        bid.setBidTime(LocalDateTime.now());

        // Atualizar valor atual do leilão
        auction.setCurrentBid(amount);
        auction.setUpdatedAt(LocalDateTime.now());

        return bidRepository.save(bid);
    }

    public List<Bid> findByAuction(Auction auction) {
        return bidRepository.findByAuctionIdOrderByAmountDesc(auction.getId());
    }

    public List<Bid> findByBidder(User bidder) {
        return bidRepository.findByBidder(bidder);
    }

    public Optional<Bid> findHighestBid(Auction auction) {
        return bidRepository.findHighestBidByAuction(auction);
    }

    public Long countBidsByAuction(Long auctionId) {
        return bidRepository.countBidsByAuctionId(auctionId);
    }

    private void validateBid(Auction auction, User bidder, BigDecimal amount) {
        // Verificar se o leilão está ativo
        if (auction.getStatus() != AuctionStatus.ACTIVE) {
            throw new RuntimeException("Leilão não está ativo para receber lances");
        }

        // Verificar se ainda está no prazo
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(auction.getStartDate()) || now.isAfter(auction.getEndDate())) {
            throw new RuntimeException("Leilão fora do período de lances");
        }

        // Verificar se o usuário não é o vendedor
        if (auction.getSeller().getId().equals(bidder.getId())) {
            throw new RuntimeException("Vendedor não pode dar lance no próprio leilão");
        }

        // Verificar valor mínimo
        BigDecimal minimumAmount = auction.getCurrentBid() != null ? auction.getCurrentBid().add(BigDecimal.ONE)
                : auction.getMinimumBid();

        if (amount.compareTo(minimumAmount) < 0) {
            throw new RuntimeException("Lance deve ser superior ao valor atual: " + minimumAmount);
        }
    }
}
