
interface PaymentGateway {
    void pay(String orderId, double amount);
}

class PayUGateway implements PaymentGateway {
    @Override
    public void pay(String orderId, double amount) {
        System.out.println("Paid ₹ " + amount + " using PayU for order: " + orderId);
    }
}

class RazorpayAPI{
    public void makePayment(String orderId, double amount) {
        System.out.println("Paid ₹ " + amount + " using Razorpay for order: " + orderId);
    }
}

// Adapter class to adapt RazorpayAPI to PaymentGateway interface
class RazorpayAdapter implements PaymentGateway {
    private RazorpayAPI razorpayAPI;

    public RazorpayAdapter(RazorpayAPI razorpayAPI) {
        this.razorpayAPI = razorpayAPI;
    }

    @Override
    public void pay(String orderId, double amount) {
        razorpayAPI.makePayment(orderId, amount);
    }
}

class CheckoutService {
    private PaymentGateway paymentGateway;
    public CheckoutService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void checkout(String orderId, double amount) {
        paymentGateway.pay(orderId, amount);
    }
}



class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new PayUGateway());
        CheckoutService checkoutService2 = new CheckoutService(new RazorpayAdapter(new RazorpayAPI()));
        checkoutService.checkout("ORD123", 1500.00);
        checkoutService2.checkout("ORD456", 2000.00);
    }
}