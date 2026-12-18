public class RazorpayBs implements IBankingSystem{
    @Override
    public boolean  processPayment(double amt){
        System.out.println("Processing payment with Razorpay Banking system");
        return true;
    }
}