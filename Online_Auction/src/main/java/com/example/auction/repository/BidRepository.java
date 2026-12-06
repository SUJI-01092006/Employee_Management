package com.example.auction.repository;

import com.example.auction.entity.Bid;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BidRepository extends JpaRepository<Bid, Long> {

    List<Bid> findByAuctionIdOrderByAmountDesc(Long auctionId);

    List<Bid> findByUserId(Long userId);

    Optional<Bid> findTopByAuctionIdOrderByAmountDesc(Long auctionId);
}
