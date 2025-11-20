package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PAYMENTS")
public class Payment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="AMOUNT", precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name="PAYMENT_DATE")
    private LocalDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    @Column(name="STATUS")
    private PaymentStatus status;

    @ManyToOne
    @JoinColumn(name="WINNER_ID")
    private User winner;

    @OneToOne
    @JoinColumn(name="AUCTION_ID", unique = true)
    private Auction auction;

    // getters / setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public User getWinner() { return winner; }
    public void setWinner(User winner) { this.winner = winner; }

    public Auction getAuction() { return auction; }
    public void setAuction(Auction auction) { this.auction = auction; }
}
