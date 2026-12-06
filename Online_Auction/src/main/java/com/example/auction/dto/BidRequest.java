package com.example.auction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BidRequest {

    private BigDecimal amount;

    private Long userId;

    private Long auctionId;
}
