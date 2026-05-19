package hr.algebra.vjezba.modul;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "account")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private BigDecimal balance;

    public Account() {}

    public Account(String username, BigDecimal balance) {
        this.username = username;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public BigDecimal getBalance() {
        return balance;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}