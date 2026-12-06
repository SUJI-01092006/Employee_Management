package com.example.auction.controller;

import com.example.auction.dto.AuctionRequest;
import com.example.auction.entity.Auction;
import com.example.auction.service.AuctionService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
@CrossOrigin(origins = "http://localhost:5173")
public class AuctionController {

    private final AuctionService service;

    public AuctionController(AuctionService service) {
        this.service = service;
    }

    @PostMapping
    public Auction createAuction(
            @RequestBody AuctionRequest request) {

        return service.createAuction(request);
    }

    @GetMapping
    public List<Auction> getAllAuctions() {
        return service.getAllAuctions();
    }

    @GetMapping("/active")
    public List<Auction> getActiveAuctions() {
        return service.getActiveAuctions();
    }

    @GetMapping("/{id}")
    public Auction getAuction(@PathVariable Long id) {
        return service.getAuction(id);
    }

    @PutMapping("/{id}")
    public Auction updateAuction(
            @PathVariable Long id,
            @RequestBody AuctionRequest request) {

        return service.updateAuction(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAuction(@PathVariable Long id) {

        service.deleteAuction(id);

        return "Auction deleted successfully";
    }

    @GetMapping("/seller/{sellerId}")
    public List<Auction> getAuctionsBySeller(
            @PathVariable Long sellerId) {

        return service.getAuctionsBySeller(sellerId);
    }

    @PostMapping("/{id}/declare-winner")
    public Auction declareWinner(@PathVariable Long id) {
        return service.declareWinner(id);
    }
}
