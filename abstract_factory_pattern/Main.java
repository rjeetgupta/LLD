interface  PaymentGateway {
    void processPayment(double amount);
}

class RazorpayGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing INR payment of " + amount + " using Razorpay.");
    }
}

class PayUGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing INR payment of " + amount + " using PayU.");
    }
}

class StripeGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing USD payment of " + amount + " using Stripe.");
    }
}

class PayPalGateway implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing USD payment of " + amount + " using PayPal.");
    }
}



interface Invoice {
    void generateInvoice();
}

class GSTInvoice implements Invoice {
    @Override
    public void generateInvoice() {
        System.out.println("Generating GST invoice for INDIA.");
    }
}
    
class USInvoice implements Invoice {
    @Override
    public void generateInvoice() {
        System.out.println("Generating US invoice for USA.");
    }
}


interface RegionFactory {
    PaymentGateway createPaymentGateway(String gatewayType);
    Invoice createInvoice();
}

class IndiaFactory implements RegionFactory {
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        switch(gatewayType.toLowerCase()) {
            case "razorpay":
                return new RazorpayGateway();
            case "payu":
                return new PayUGateway();
            default:
                throw new IllegalArgumentException("Invalid payment gateway type in India.");
        }
    }

    @Override
    public Invoice createInvoice() {
        return new GSTInvoice();
    }
}

class USFactory implements RegionFactory {
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        switch(gatewayType.toLowerCase()) {
            case "stripe":
                return new StripeGateway();
            case "paypal":
                return new PayPalGateway();
            default:
                throw new IllegalArgumentException("Invalid payment gateway type in US.");
        }
    }

    @Override
    public Invoice createInvoice() {
        return new USInvoice();
    }
}

// class CheckoutService {
//     private String gatewayType;
//     public CheckoutService(String gatewayType) {
//         this.gatewayType = gatewayType;
//     }

//     public void checkOut(double amount) {
//         if(gatwayType == "Razorpay") {
//             PaymentGateway gateway = new RazorpayGateway();
//             gateway.processPayment(amount);
//         } else if(gatewayType == "PayU") {
//             PaymentGateway gateway = new PayUGateway();
//             gateway.processPayment(amount);
//         } else {
//             System.out.println("Invalid payment gateway type.");
//         }

//         Invoice invoice = new GSTInvoice();
//         invoice.generateInvoice();
//     }
// }

class CheckoutService {
    private PaymentGateway paymentGateway;
    private Invoice invoice;
    private String gatewayType;

    public CheckoutService(RegionFactory factory, String gatewayType) {
        this.gatewayType = gatewayType;
        this.paymentGateway = factory.createPaymentGateway(gatewayType);
        this.invoice = factory.createInvoice();
    }

    public void completeOder(double amount) {
        // log
        paymentGateway.processPayment(amount);
        invoice.generateInvoice();
    }
}


class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new IndiaFactory(), "Razorpay");
        CheckoutService checkoutServiceUS = new CheckoutService(new USFactory(), "Stripe");
    }
}