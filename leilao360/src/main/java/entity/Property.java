package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "PROPERTIES")
public class Property implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="TITLE", nullable = false)
    private String title;
    @Column(name="DESCRIPTION")
    private String description;

    @Column(name = "CLIENT_ESTIMATED_VALUE", precision = 19, scale = 2, nullable = false)
    private BigDecimal clientEstimatedValue;

    @ManyToOne
    @JoinColumn(name = "OWNER_ID", nullable = false)
    private User owner;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getClientEstimatedValue() { return clientEstimatedValue; }
    public void setClientEstimatedValue(BigDecimal clientEstimatedValue) {
        this.clientEstimatedValue = clientEstimatedValue;
    }

    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
}
