package com.example.auction.controller;

import com.example.auction.dto.BidRequest;
import com.example.auction.entity.Bid;
import com.example.auction.service.BidService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bids")
@CrossOrigin(origins = "http://localhost:5173")
public class BidController {

    private final BidService service;

    public BidController(BidService service) {
        this.service = service;
    }

    @PostMapping
    public Bid placeBid(@RequestBody BidRequest request) {
        return service.placeBid(request);
    }

    @GetMapping("/auction/{auctionId}")
    public List<Bid> getBidsByAuction(
            @PathVariable Long auctionId) {

        return service.getBidsByAuction(auctionId);
    }

    @GetMapping("/user/{userId}")
    public List<Bid> getBidsByUser(
            @PathVariable Long userId) {

        return service.getBidsByUser(userId);
    }

    @GetMapping("/highest/{auctionId}")
    public Bid getHighestBid(@PathVariable Long auctionId) {
        return service.getHighestBid(auctionId);
    }
}
