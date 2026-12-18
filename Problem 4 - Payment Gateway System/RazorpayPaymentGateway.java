public class RazorpayPaymentGateway extends IPaymentGateway{

    RazorpayPaymentGateway(){
        bankingSystem = new RazorpayBs();
    }
    public boolean validatePayment(PaymentRequest req){
        if(req.amount<=0){
            System.out.println("Amount less than 0");
            return false;
        }
        return true;
    }
    public boolean initiatePaymet(PaymentRequest req){
        System.out.println("Intiating Razorpay payment request of "+req.sender+" for "+req.receiver
        +" of ₹"+req.amount);
        return bankingSystem.processPayment(req.amount);
    }
    public boolean confirmPayment(PaymentRequest req){
        System.out.println("Confirming payment for "+req.sender);
        return true;
    }

}