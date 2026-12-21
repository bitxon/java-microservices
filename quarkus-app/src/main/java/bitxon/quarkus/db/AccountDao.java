package bitxon.quarkus.db;

import bitxon.quarkus.db.model.Account;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class AccountDao implements PanacheRepository<Account> {

    @Override
    public PanacheQuery<Account> findAll() {
        return find("SELECT a FROM Account a LEFT JOIN FETCH a.wallets");
    }

    @Override
    public Optional<Account> findByIdOptional(Long id) {
        return find("SELECT a FROM Account a LEFT JOIN FETCH a.wallets WHERE a.id = ?1", id).singleResultOptional();
    }

    public Account save(Account account) {
        this.persist(account);
        return account;
    }
}
