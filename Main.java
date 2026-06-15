public class Main {
    public static void main(String[] args) {
        executarFactoryMethod();
        executarAdapter();
        executarStrategy();
    }

    private static void executarFactoryMethod() {
        String message = "Bem-vindo ao sistema!";

        NotificationService emailService = new NotificationService(new EmailNotificationFactory());
        emailService.sendNotification(message);

        NotificationService smsService = new NotificationService(new SMSNotificationFactory());
        smsService.sendNotification(message);

        NotificationService pushService = new NotificationService(new PushNotificationFactory());
        pushService.sendNotification(message);
    }

    private static void executarAdapter() {
        LegacyLogger legacy = new LegacyLogger();
        Logger logger = new LegacyLoggerAdapter(legacy);
        Application app = new Application(logger);
        app.run();
    }

    private static void executarStrategy() {
        Cart cart = new Cart(200, new NoDiscount());
        System.out.println("Total (sem desconto): " + cart.total());

        cart.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("Total (10%): " + cart.total());

        cart.setDiscountStrategy(new FixedDiscount(20));
        System.out.println("Total (-20): " + cart.total());

        cart.setDiscountStrategy(new FixedDiscount(250));
        System.out.println("Total (-250, mínimo 0): " + cart.total());
    }
}
