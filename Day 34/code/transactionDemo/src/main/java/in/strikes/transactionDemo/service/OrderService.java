package in.saurabh_yadav.transactionDemo.service;

import in.saurabh_yadav.transactionDemo.entity.Order;
import in.saurabh_yadav.transactionDemo.repository.OrderRepository;
import in.saurabh_yadav.transactionDemo.repository.PaymentAuditRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private OrderRepository orderRepository;
    private PaymentAuditService paymentAuditService;

    public OrderService(OrderRepository orderRepository,
                        PaymentAuditService paymentAuditService) {
        this.orderRepository = orderRepository;
        this.paymentAuditService = paymentAuditService;
    }

    @Transactional
    public void placeOrder(Order order) {
        orderRepository.save(order);

        paymentAuditService.audit(order);
    }
}
