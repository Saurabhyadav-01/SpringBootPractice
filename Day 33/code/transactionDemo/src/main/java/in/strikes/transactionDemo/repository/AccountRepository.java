package in.saurabh_yadav.transactionDemo.repository;

import in.saurabh_yadav.transactionDemo.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
