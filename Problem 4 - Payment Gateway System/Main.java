
public class Main {

    public static void main(String[] args) {

        GatewayFactory factory = GatewayFactory.getInstance();

        // Payment 1: Paytm
        System.out.println("===== PAYTM PAYMENT =====");

        IPaymentGateway paytm =
                factory.getGateway(GatewayType.PAYTM);

        PaymentRequest req1 =
                new PaymentRequest("Kunal", "Rahul", 2500);

        boolean result1 = paytm.processPayment(req1);

        System.out.println("Paytm Payment Status: " +
                (result1 ? "SUCCESS" : "FAILED"));


        // Payment 2: Razorpay
        System.out.println("\n===== RAZORPAY PAYMENT =====");

        IPaymentGateway razorpay =
                factory.getGateway(GatewayType.RAZORPAY);

        PaymentRequest req2 =
                new PaymentRequest("Kunal", "Amit", 5000);

        boolean result2 = razorpay.processPayment(req2);

        System.out.println("Razorpay Payment Status: " +
                (result2 ? "SUCCESS" : "FAILED"));


        // Payment 3: Invalid payment
        System.out.println("\n===== INVALID PAYMENT =====");

        IPaymentGateway paytm2 =
                factory.getGateway(GatewayType.PAYTM);

        PaymentRequest req3 =
                new PaymentRequest("Kunal", "Rahul", -500);

        boolean result3 = paytm2.processPayment(req3);

        System.out.println("Invalid Payment Status: " +
                (result3 ? "SUCCESS" : "FAILED"));
    }
}
