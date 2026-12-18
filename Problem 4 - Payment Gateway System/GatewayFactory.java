public class GatewayFactory{
    private static GatewayFactory instance;
    private GatewayFactory(){

    }

    public static GatewayFactory getInstance(){
        if(instance==null){
            instance = new GatewayFactory();
        }
        return instance;
    }

    public IPaymentGateway getGateway(GatewayType type){
        if(type==GatewayType.PAYTM){
            IPaymentGateway paymentGateway = new PaytmPaymentGateway();
            return new PaymentGatewayProxy(paymentGateway,3);
        }else{
            IPaymentGateway paymentGateway = new RazorpayPaymentGateway();
            return new PaymentGatewayProxy(paymentGateway,1);
        }
    }
}