package com.proj_leilao2.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.Bid;
import com.proj_leilao2.demo.entities.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {

    List<Bid> findByAuction(Auction auction);

    List<Bid> findByBidder(User bidder);

    @Query("SELECT b FROM Bid b WHERE b.auction.id = :auctionId ORDER BY b.amount DESC")
    List<Bid> findByAuctionIdOrderByAmountDesc(@Param("auctionId") Long auctionId);

    @Query("SELECT b FROM Bid b WHERE b.auction.id = :auctionId ORDER BY b.bidTime DESC")
    List<Bid> findByAuctionIdOrderByBidTimeDesc(@Param("auctionId") Long auctionId);

    @Query("SELECT b FROM Bid b WHERE b.auction = :auction ORDER BY b.amount DESC LIMIT 1")
    Optional<Bid> findHighestBidByAuction(@Param("auction") Auction auction);

    @Query("SELECT COUNT(b) FROM Bid b WHERE b.auction.id = :auctionId")
    Long countBidsByAuctionId(@Param("auctionId") Long auctionId);
}
