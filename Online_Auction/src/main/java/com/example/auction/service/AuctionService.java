package com.example.auction.service;

import com.example.auction.dto.AuctionRequest;
import com.example.auction.entity.Auction;
import com.example.auction.repository.AuctionRepository;
import com.example.auction.repository.UserRepository;
import com.example.auction.repository.BidRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuctionService {

    private final AuctionRepository repository;
    private final UserRepository userRepository;
    private final BidRepository bidRepository;

    public AuctionService(
            AuctionRepository repository,
            UserRepository userRepository,
            BidRepository bidRepository) {

        this.repository = repository;
        this.userRepository = userRepository;
        this.bidRepository = bidRepository;
    }

    public Auction createAuction(AuctionRequest request) {

        if (request.getStartingPrice() == null ||
            request.getStartingPrice().signum() <= 0) {
            throw new IllegalArgumentException("Invalid starting price");
        }

        if (request.getEndTime() == null ||
            !request.getEndTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid end time");
        }

        if (!userRepository.existsById(request.getSellerId())) {
            throw new IllegalArgumentException("Seller not found");
        }

        Auction auction = new Auction();
        auction.setProductName(request.getProductName());
        auction.setDescription(request.getDescription());
        auction.setStartingPrice(request.getStartingPrice());
        auction.setCurrentPrice(request.getStartingPrice());
        auction.setEndTime(request.getEndTime());
        auction.setSellerId(request.getSellerId());
        auction.setStatus("ACTIVE");

        return repository.save(auction);
    }

    public List<Auction> getAllAuctions() {
        return repository.findAll();
    }

    public List<Auction> getActiveAuctions() {
        return repository.findByStatus("ACTIVE")
                .stream()
                .filter(a -> a.getEndTime().isAfter(LocalDateTime.now()))
                .toList();
    }

    public Auction getAuction(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Auction not found"));
    }

    public Auction updateAuction(Long id, AuctionRequest request) {

        Auction auction = getAuction(id);

        if (!"ACTIVE".equals(auction.getStatus()) ||
            !auction.getEndTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Auction is not active");
        }

        if (request.getProductName() != null) {
            auction.setProductName(request.getProductName());
        }

        if (request.getDescription() != null) {
            auction.setDescription(request.getDescription());
        }

        if (request.getEndTime() != null) {
            if (!request.getEndTime().isAfter(LocalDateTime.now())) {
                throw new IllegalArgumentException("Invalid end time");
            }
            auction.setEndTime(request.getEndTime());
        }

        return repository.save(auction);
    }

    public void deleteAuction(Long id) {

        Auction auction = getAuction(id);

        if (!"ACTIVE".equals(auction.getStatus())) {
            throw new IllegalArgumentException("Auction is not active");
        }

        repository.delete(auction);
    }

    public List<Auction> getAuctionsBySeller(Long sellerId) {
        return repository.findBySellerId(sellerId);
    }

    public Auction declareWinner(Long id) {

        Auction auction = getAuction(id);

        if (LocalDateTime.now().isBefore(auction.getEndTime())) {
            throw new IllegalArgumentException("Auction has not ended yet");
        }

        var highestBid = bidRepository
                .findTopByAuctionIdOrderByAmountDesc(id);

        if (highestBid.isPresent()) {
            auction.setWinnerId(highestBid.get().getUserId());
        }

        auction.setStatus("ENDED");

        return repository.save(auction);
    }
}
