package in.saurabh_yadav.payment;

public class UPIPaymentService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Paying via UPI");
    }
}
