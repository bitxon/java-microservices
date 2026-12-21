package bitxon.dropwizard.db.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "account")
@NamedQuery(
    name = "bitxon.dropwizard.db.model.Account.findAll",
    query = "SELECT a FROM Account a LEFT JOIN FETCH a.wallets"
)
@NamedQuery(
    name = "bitxon.dropwizard.db.model.Account.findById",
    query = "SELECT a FROM Account a LEFT JOIN FETCH a.wallets WHERE a.id = :id"
)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;
    @Column(name = "primary_currency", nullable = false)
    private String primaryCurrency;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id", nullable = false, updatable = false)
    private List<Wallet> wallets;

    public Optional<Wallet> findWallet(String currency) {
        return wallets.stream()
            .filter(wallet -> wallet.getCurrency().equals(currency))
            .findFirst();
    }

}
