package com.Bank.Management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "transfers")
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transfer_id")
    private Long transferId;

    @CreationTimestamp
    @Column(name = "transfer_date", nullable = false, updatable = false)
    private LocalDateTime transferDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_client_id", nullable = false)
    private Client sourceClient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_client_id", nullable = false)
    private Client destinationClient;

    @Column(name = "amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "source_balance_after", nullable = false, precision = 19, scale = 2)
    private BigDecimal sourceBalanceAfter;

    @Column(name = "destination_balance_after", nullable = false, precision = 19, scale = 2)
    private BigDecimal destinationBalanceAfter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "performed_by_user_id", nullable = false)
    private User performedBy;

    public Transfer() {
    }
}