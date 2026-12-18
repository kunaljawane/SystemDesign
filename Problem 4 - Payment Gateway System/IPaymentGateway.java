public abstract class IPaymentGateway{
    IBankingSystem bankingSystem;

    IPaymentGateway(){
        bankingSystem = null;
    }

    public boolean processPayment(PaymentRequest req){
        if(!validatePayment(req)){
            System.out.println("Payment Validation failled");
            return false;
        }
        if(!initiatePaymet(req)){
            System.out.println("Payment Intialization failled");
            return false;
        }
        if(!confirmPayment(req)){
            System.out.println("Payment Confirmation failled");
            return false;
        }
        return true;
    }

    public abstract boolean validatePayment(PaymentRequest req);
    public abstract boolean initiatePaymet(PaymentRequest req);
    public abstract boolean confirmPayment(PaymentRequest req);


}