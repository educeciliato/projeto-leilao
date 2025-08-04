package com.proj_leilao2.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.proj_leilao2.demo.entities.Auction;
import com.proj_leilao2.demo.entities.User;
import com.proj_leilao2.demo.entities.enums.AuctionStatus;
import com.proj_leilao2.demo.services.AuctionService;
import com.proj_leilao2.demo.services.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
@CrossOrigin(origins = "*")
public class AuctionController {

    @Autowired
    private AuctionService auctionService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<Auction> createAuction(@Validated @RequestBody Auction auction) {
        try {
            Auction createdAuction = auctionService.createAuction(auction);
            return ResponseEntity.ok(createdAuction);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Auction> getAuctionById(@PathVariable Long id) {
        try {
            Auction auction = auctionService.findById(id);
            return ResponseEntity.ok(auction);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Auction>> getAllAuctions() {
        List<Auction> auctions = auctionService.findAll();
        return ResponseEntity.ok(auctions);
    }

    @GetMapping("/active")
    public ResponseEntity<List<Auction>> getActiveAuctions() {
        List<Auction> activeAuctions = auctionService.findActiveAuctions();
        return ResponseEntity.ok(activeAuctions);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Auction>> getAuctionsByStatus(@PathVariable AuctionStatus status) {
        List<Auction> auctions = auctionService.findByStatus(status);
        return ResponseEntity.ok(auctions);
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<Auction>> getAuctionsBySeller(@PathVariable Long sellerId) {
        try {
            User seller = userService.findById(sellerId);
            List<Auction> auctions = auctionService.findBySeller(seller);
            return ResponseEntity.ok(auctions);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Auction> updateAuction(@PathVariable Long id, @Validated @RequestBody Auction auction) {
        try {
            Auction updatedAuction = auctionService.updateAuction(id, auction);
            return ResponseEntity.ok(updatedAuction);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/start")
    public ResponseEntity<Void> startAuction(@PathVariable Long id) {
        try {
            auctionService.startAuction(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/finish")
    public ResponseEntity<Void> finishAuction(@PathVariable Long id, @RequestParam Long winnerId) {
        try {
            User winner = userService.findById(winnerId);
            auctionService.finishAuction(id, winner);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAuction(@PathVariable Long id) {
        try {
            auctionService.cancelAuction(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}