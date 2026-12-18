public class PaymentGatewayProxy extends IPaymentGateway{
     IPaymentGateway realPG;
     int retries;

     PaymentGatewayProxy(IPaymentGateway realPG,int retries){
        this.realPG=realPG;
        this.retries=retries;
     }

     public boolean processPayment(PaymentRequest req){
        boolean res = false;
        for(int i=0;i<retries;i++){
            if(i>0){
                System.out.println("Proxy Retying payment...Attempt "+i+1);

            }
            res = realPG.processPayment(req);
            if(res){
                break;
            }
        }
        if(!res){
            System.out.println("Payment failled after "+retries+" attmepts");
        }
        return res;
     }

    public boolean validatePayment(PaymentRequest req){
        return realPG.validatePayment(req);
    }
    public boolean initiatePaymet(PaymentRequest req){
        return realPG.initiatePaymet(req);
    }
    public  boolean confirmPayment(PaymentRequest req){
        return realPG.confirmPayment(req);
    }


} 