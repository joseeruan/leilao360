package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "AUCTIONEERS")
public class Auctioneer extends User {

    private String creci; 

    public String getCreci() { return creci; }
    public void setCreci(String creci) { this.creci = creci; }
}
