package hm8_1;

public class adapter {

    public interface IPaymentProcessor {
        void ProcessPayment(double amount);
    }

    public static class PayPalPaymentProcessor implements IPaymentProcessor {
        private final String merchantId;

        public PayPalPaymentProcessor(String merchantId) {
            this.merchantId = merchantId;
        }

        @Override
        public void ProcessPayment(double amount) {
            System.out.printf("[PayPal] Merchant: %s. Charging $%.2f via PayPal... OK.%n", merchantId, amount);
        }
    }

    public static class StripePaymentService {
        public void MakeTransaction(double totalAmount) {
            System.out.printf("[StripeService] Executing Stripe transaction for $%.2f%n", totalAmount);
        }
    }

    public static class StripePaymentAdapter implements IPaymentProcessor {
        private final StripePaymentService stripeService;
        private final String apiKey;

        public StripePaymentAdapter(StripePaymentService stripeService, String apiKey) {
            this.stripeService = stripeService;
            this.apiKey = apiKey;
        }

        @Override
        public void ProcessPayment(double amount) {
            System.out.printf("[StripeAdapter] Using API key '%s' to process $%.2f via Stripe...%n", apiKey, amount);
            stripeService.MakeTransaction(amount);
            System.out.println("[StripeAdapter] Done.");
        }
    }

    public static class SquarePaymentGateway {
        public void charge(int amountInCents) {
            System.out.printf("[SquareGateway] Charging %d cents through Square.%n", amountInCents);
        }
    }

    public static class SquarePaymentAdapter implements IPaymentProcessor {
        private final SquarePaymentGateway gateway;
        private final String locationId;

        public SquarePaymentAdapter(SquarePaymentGateway gateway, String locationId) {
            this.gateway = gateway;
            this.locationId = locationId;
        }

        @Override
        public void ProcessPayment(double amount) {
            int cents = (int) Math.round(amount * 100);
            System.out.printf("[SquareAdapter] Location %s: converting $%.2f -> %d cents and charging via Square.%n",
                              locationId, amount, cents);
            gateway.charge(cents);
            System.out.println("[SquareAdapter] Done.");
        }
    }

    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor("merchant-123");
        IPaymentProcessor stripe = new StripePaymentAdapter(new StripePaymentService(), "stripe-api-key-XYZ");
        IPaymentProcessor square = new SquarePaymentAdapter(new SquarePaymentGateway(), "location-456");

        System.out.println("=== Тест 1: Оплата $25.00 через PayPal ===");
        paypal.ProcessPayment(25.00);

        System.out.println("\n=== Тест 2: Оплата $13.45 через Stripe (адаптер) ===");
        stripe.ProcessPayment(13.45);

        System.out.println("\n=== Тест 3: Оплата $7.99 через Square (адаптер) ===");
        square.ProcessPayment(7.99);

        System.out.println("\n=== Тест 4: Унифицированная обработка потока платежей ===");
        IPaymentProcessor[] processors = { paypal, stripe, square };
        double[] amounts = { 5.0, 9.5, 12.25 };
        for (int i = 0; i < processors.length; i++) {
            System.out.printf("-> Processor %d processing $%.2f%n", i+1, amounts[i]);
            processors[i].ProcessPayment(amounts[i]);
            System.out.println();
        }

        System.out.println("Все тесты завершены.");
    }
}
