package bitxon.spring.db;

import bitxon.spring.db.model.Account;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface AccountDao extends JpaRepository<Account, Long> {

    @Override
    @EntityGraph(attributePaths = "wallets")
    List<Account> findAll();

    @Override
    @EntityGraph(attributePaths = "wallets")
    Optional<Account> findById(Long id);

    @Override
    <S extends Account> S save(S entity);

}
