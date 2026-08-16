package in.saurabh_yadav.transactionDemo.repository;

import in.saurabh_yadav.transactionDemo.entity.TransferRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<TransferRecord, Long> {
}
