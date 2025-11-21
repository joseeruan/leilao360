package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "AUCTIONEERS")
@DiscriminatorValue("Auctioneer")
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
public class Auctioneer extends User {
    @Column(name = "CRECI")
    private String creci; 

    public String getCreci() { return creci; }
    public void setCreci(String creci) { this.creci = creci; }
}
