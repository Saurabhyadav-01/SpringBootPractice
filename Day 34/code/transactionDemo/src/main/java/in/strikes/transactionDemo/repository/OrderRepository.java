package in.saurabh_yadav.transactionDemo.repository;

import in.saurabh_yadav.transactionDemo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {


}
