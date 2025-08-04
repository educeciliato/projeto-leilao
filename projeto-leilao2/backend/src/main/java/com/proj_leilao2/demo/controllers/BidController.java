package com.proj_leilao2.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.Bid;
import com.proj_leilao2.demo.entities.User;
import com.proj_leilao2.demo.services.BidService;
import com.proj_leilao2.demo.services.AuctionService;
import com.proj_leilao2.demo.services.UserService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bids")
@CrossOrigin(origins = "*")
public class BidController {

    @Autowired
    private BidService bidService;

    @Autowired
    private AuctionService auctionService;

    @Autowired
    private UserService userService;

    // DTO para criar lance
    public static class CreateBidDTO {
        private Long auctionId;
        private Long bidderId;
        private BigDecimal amount;

        // Getters e Setters
        public Long getAuctionId() {
            return auctionId;
        }

        public void setAuctionId(Long auctionId) {
            this.auctionId = auctionId;
        }

        public Long getBidderId() {
            return bidderId;
        }

        public void setBidderId(Long bidderId) {
            this.bidderId = bidderId;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }

    @PostMapping
    public ResponseEntity<Bid> placeBid(@RequestBody CreateBidDTO bidDTO) {
        try {
            User bidder = userService.findById(bidDTO.getBidderId());
            Bid bid = bidService.placeBid(bidDTO.getAuctionId(), bidder, bidDTO.getAmount());
            return ResponseEntity.ok(bid);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/auction/{auctionId}")
    public ResponseEntity<List<Bid>> getBidsByAuction(@PathVariable Long auctionId) {
        try {
            Auction auction = auctionService.findById(auctionId);
            List<Bid> bids = bidService.findByAuction(auction);
            return ResponseEntity.ok(bids);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/bidder/{bidderId}")
    public ResponseEntity<List<Bid>> getBidsByBidder(@PathVariable Long bidderId) {
        try {
            User bidder = userService.findById(bidderId);
            List<Bid> bids = bidService.findByBidder(bidder);
            return ResponseEntity.ok(bids);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/auction/{auctionId}/highest")
    public ResponseEntity<Bid> getHighestBid(@PathVariable Long auctionId) {
        try {
            Auction auction = auctionService.findById(auctionId);
            Optional<Bid> highestBid = bidService.findHighestBid(auction);

            if (highestBid.isPresent()) {
                return ResponseEntity.ok(highestBid.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/auction/{auctionId}/count")
    public ResponseEntity<Long> countBidsByAuction(@PathVariable Long auctionId) {
        try {
            Long count = bidService.countBidsByAuction(auctionId);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}