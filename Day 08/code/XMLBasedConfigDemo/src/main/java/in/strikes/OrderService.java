package in.saurabh_yadav;

import in.saurabh_yadav.payment.PaymentService;

public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

//    public void setPaymentServiceBean(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder() {

        paymentService.pay();

        System.out.println("Order Placed");
    }
}
