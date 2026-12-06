package com.example.auction.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
public class Auction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private String description;

    private BigDecimal startingPrice;

    private BigDecimal currentPrice;

    private LocalDateTime endTime;

    private String status;

    private Long sellerId;

    private Long winnerId;
}
