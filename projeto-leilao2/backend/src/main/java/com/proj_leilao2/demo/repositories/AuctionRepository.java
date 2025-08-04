package com.proj_leilao2.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.User;
import com.proj_leilao2.demo.entities.enums.AuctionStatus;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuctionRepository extends JpaRepository<Auction, Long> {

    List<Auction> findByStatus(AuctionStatus status);

    List<Auction> findBySeller(User seller);

    List<Auction> findByWinner(User winner);

    @Query("SELECT a FROM Auction a WHERE a.startDate <= :now AND a.endDate >= :now")
    List<Auction> findActiveAuctions(@Param("now") LocalDateTime now);

    @Query("SELECT a FROM Auction a WHERE a.endDate < :now AND a.status = 'ACTIVE'")
    List<Auction> findExpiredAuctions(@Param("now") LocalDateTime now);

    @Query("SELECT a FROM Auction a WHERE a.seller.id = :sellerId")
    List<Auction> findBySellerKd(@Param("sellerId") Long sellerId);

    @Query("SELECT a FROM Auction a WHERE a.title LIKE %:title%")
    List<Auction> findByTitleContaining(@Param("title") String title);
}
