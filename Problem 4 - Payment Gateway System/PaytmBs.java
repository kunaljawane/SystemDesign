public class PaytmBs implements IBankingSystem{
    @Override
    public boolean processPayment(double amt){
        System.out.println("Payment processed by Paytm Banking system");
        return true;
    }
}