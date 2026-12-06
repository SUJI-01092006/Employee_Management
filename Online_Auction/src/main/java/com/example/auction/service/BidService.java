package com.example.auction.service;

import com.example.auction.dto.BidRequest;
import com.example.auction.entity.Auction;
import com.example.auction.entity.Bid;
import com.example.auction.repository.AuctionRepository;
import com.example.auction.repository.BidRepository;
import com.example.auction.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BidService {

    private final BidRepository bidRepository;
    private final AuctionRepository auctionRepository;
    private final UserRepository userRepository;

    public BidService(
            BidRepository bidRepository,
            AuctionRepository auctionRepository,
            UserRepository userRepository) {

        this.bidRepository = bidRepository;
        this.auctionRepository = auctionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Bid placeBid(BidRequest request) {

        Auction auction = auctionRepository.findById(
                request.getAuctionId())
                .orElseThrow(() ->
                    new IllegalArgumentException("Auction not found"));

        if (!userRepository.existsById(request.getUserId())) {
            throw new IllegalArgumentException("User not found");
        }

        if (!"ACTIVE".equals(auction.getStatus())) {
            throw new IllegalArgumentException("Auction is not active");
        }

        if (!auction.getEndTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Auction has ended");
        }

        if (request.getUserId().equals(auction.getSellerId())) {
            throw new IllegalArgumentException("Seller cannot bid on own auction");
        }

        BigDecimal amount = request.getAmount();

        if (amount == null ||
            amount.compareTo(auction.getCurrentPrice()) <= 0) {
            throw new IllegalArgumentException(
                "Bid must be higher than current price");
        }

        Bid bid = new Bid();

        bid.setAmount(amount);
        bid.setUserId(request.getUserId());
        bid.setAuctionId(request.getAuctionId());
        bid.setBidTime(LocalDateTime.now());

        auction.setCurrentPrice(amount);

        auctionRepository.save(auction);

        return bidRepository.save(bid);
    }

    public List<Bid> getBidsByAuction(Long auctionId) {

        return bidRepository
                .findByAuctionIdOrderByAmountDesc(auctionId);
    }

    public List<Bid> getBidsByUser(Long userId) {

        return bidRepository.findByUserId(userId);
    }

    public Bid getHighestBid(Long auctionId) {

        return bidRepository
                .findTopByAuctionIdOrderByAmountDesc(auctionId)
                .orElse(null);
    }
}
