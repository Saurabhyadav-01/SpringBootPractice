package in.saurabh_yadav.transactionDemo.repository;

import in.saurabh_yadav.transactionDemo.entity.PaymentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentAuditRepository extends JpaRepository<PaymentAudit, Long> {
}
