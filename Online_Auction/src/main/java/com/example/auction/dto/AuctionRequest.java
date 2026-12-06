package com.example.auction.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AuctionRequest {

    private String productName;

    private String description;

    private BigDecimal startingPrice;

    private LocalDateTime endTime;

    private Long sellerId;
}
