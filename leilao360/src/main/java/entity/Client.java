package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "CLIENTS")
@DiscriminatorValue("Client")
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
public class Client extends User {
    @Column(name = "CPF")
    private String cpf; 

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
}
