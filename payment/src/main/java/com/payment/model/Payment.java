package com.payment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "payment")
@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;

    private BigDecimal amount;
    // cascade cartları otomotik kaydeder , orphanRemovel dersen listeden bir kart çıkarırsam db de otomotik silinir
    @OneToOne
    @JoinColumn(name = "card_id")
    private Card card;

    private PaymentStatus status;

    private LocalDateTime createdAt;

    @PrePersist
    public void prepersist() {
        this.createdAt = LocalDateTime.now();
    }

}
