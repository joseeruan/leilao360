package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "BIDS")
public class Bid implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="AMOUNT", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name="PLACED_AT")
    private LocalDateTime placedAt;

    @ManyToOne
    @JoinColumn(name="BIDDER_ID", nullable = false)
    private User bidder;

    @ManyToOne
    @JoinColumn(name="AUCTION_ID", nullable = false)
    private Auction auction;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getPlacedAt() { return placedAt; }
    public void setPlacedAt(LocalDateTime placedAt) { this.placedAt = placedAt; }

    public User getBidder() { return bidder; }
    public void setBidder(User bidder) { this.bidder = bidder; }

    public Auction getAuction() { return auction; }
    public void setAuction(Auction auction) { this.auction = auction; }
}
