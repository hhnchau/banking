package net.kingpes.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    public Transaction(Long id, Long fromId, Long toId, BigDecimal amount, String type, String status, LocalDateTime createdAt) {
        this.id = id;
        this.fromId = fromId;
        this.toId = toId;
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
    }

    private Long id;
    private final Long fromId;
    private final Long toId;
    private final BigDecimal amount;
    private final String type; /// TRANSFER
    private final String status; /// SUCCESS,  FAILED
    private final LocalDateTime createdAt;


    public Transaction(Long fromId, Long toId, BigDecimal amount, String type, String status) {
        this.fromId = fromId;
        this.toId = toId;
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.createdAt = LocalDateTime.now();
    }



    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getFromId() {
        return fromId;
    }

    public Long getToId() {
        return toId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
