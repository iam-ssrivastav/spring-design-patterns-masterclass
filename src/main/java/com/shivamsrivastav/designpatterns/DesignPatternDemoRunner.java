package com.shivamsrivastav.designpatterns;

import com.shivamsrivastav.designpatterns.behavioral.chain.Level1SupportHandler;
import com.shivamsrivastav.designpatterns.behavioral.chain.Level2SupportHandler;
import com.shivamsrivastav.designpatterns.behavioral.chain.SupportHandler;
import com.shivamsrivastav.designpatterns.behavioral.command.Light;
import com.shivamsrivastav.designpatterns.behavioral.command.LightOffCommand;
import com.shivamsrivastav.designpatterns.behavioral.command.LightOnCommand;
import com.shivamsrivastav.designpatterns.behavioral.command.RemoteControl;
import com.shivamsrivastav.designpatterns.behavioral.observer.OrderPlacedEvent;
import com.shivamsrivastav.designpatterns.behavioral.state.OrderContext;
import com.shivamsrivastav.designpatterns.behavioral.strategy.CheckoutService;
import com.shivamsrivastav.designpatterns.behavioral.strategy.CreditCardStrategy;
import com.shivamsrivastav.designpatterns.behavioral.strategy.PayPalStrategy;
import com.shivamsrivastav.designpatterns.behavioral.template.OnlineOrderProcessor;
import com.shivamsrivastav.designpatterns.behavioral.template.OrderProcessor;
import com.shivamsrivastav.designpatterns.behavioral.template.StoreOrderProcessor;
import com.shivamsrivastav.designpatterns.creational.abstractfactory.DarkThemeFactory;
import com.shivamsrivastav.designpatterns.creational.abstractfactory.LightThemeFactory;
import com.shivamsrivastav.designpatterns.creational.abstractfactory.UIFactory;
import com.shivamsrivastav.designpatterns.creational.builder.Order;
import com.shivamsrivastav.designpatterns.creational.factory.Notification;
import com.shivamsrivastav.designpatterns.creational.factory.NotificationFactory;
import com.shivamsrivastav.designpatterns.creational.prototype.Shape;
import com.shivamsrivastav.designpatterns.creational.prototype.ShapeCache;
import com.shivamsrivastav.designpatterns.creational.singleton.LoggerService;
import com.shivamsrivastav.designpatterns.structural.adapter.LegacyPaymentGateway;
import com.shivamsrivastav.designpatterns.structural.adapter.PaymentAdapter;
import com.shivamsrivastav.designpatterns.structural.adapter.PaymentProcessor;
import com.shivamsrivastav.designpatterns.structural.composite.Department;
import com.shivamsrivastav.designpatterns.structural.composite.Developer;
import com.shivamsrivastav.designpatterns.structural.composite.Manager;
import com.shivamsrivastav.designpatterns.structural.decorator.BasicNotifier;
import com.shivamsrivastav.designpatterns.structural.decorator.MessageNotifier;
import com.shivamsrivastav.designpatterns.structural.decorator.UrgentMessageDecorator;
import com.shivamsrivastav.designpatterns.structural.facade.ShopFacade;
import com.shivamsrivastav.designpatterns.structural.proxy.Database;
import com.shivamsrivastav.designpatterns.structural.proxy.DatabaseProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Runner to demonstrate all Design Patterns.
 *
 * @author Shivam Srivastav
 */
@Component
public class DesignPatternDemoRunner implements CommandLineRunner {

    @Autowired
    private LoggerService loggerService;

    @Autowired
    private NotificationFactory notificationFactory;

    @Autowired
    private ShopFacade shopFacade;

    @Autowired
    private CheckoutService checkoutService;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("==========================================");
        System.out.println("       DESIGN PATTERNS DEMO START         ");
        System.out.println("==========================================");

        // 1. Singleton
        System.out.println("\n--- 1. Singleton Pattern ---");
        loggerService.log("This message is logged by the Singleton LoggerService.");

        // 2. Factory Method
        System.out.println("\n--- 2. Factory Method Pattern ---");
        Notification email = notificationFactory.createNotification("EMAIL");
        email.notifyUser();
        Notification sms = notificationFactory.createNotification("SMS");
        sms.notifyUser();

        // 3. Builder
        System.out.println("\n--- 3. Builder Pattern ---");
        Order order = Order.builder()
                .orderId("ORD-1001")
                .productName("Laptop")
                .quantity(1)
                .price(1500.00)
                .shippingAddress("123 Tech Street")
                .isGift(true)
                .build();
        System.out.println("Created Order: " + order);

        // 4. Adapter
        System.out.println("\n--- 4. Adapter Pattern ---");
        LegacyPaymentGateway legacyGateway = new LegacyPaymentGateway();
        PaymentProcessor adapter = new PaymentAdapter(legacyGateway);
        adapter.processPayment(500.00);

        // 5. Facade
        System.out.println("\n--- 5. Facade Pattern ---");
        shopFacade.placeOrder("PROD-555", "ORD-1001");

        // 6. Decorator
        System.out.println("\n--- 6. Decorator Pattern ---");
        MessageNotifier notifier = new BasicNotifier();
        notifier.send("Hello World!");

        MessageNotifier urgentNotifier = new UrgentMessageDecorator(new BasicNotifier());
        urgentNotifier.send("Server Down!");

        // 7. Strategy
        System.out.println("\n--- 7. Strategy Pattern ---");
        checkoutService.processOrder(100.0, new CreditCardStrategy("John Doe", "1234567890123456", "123", "12/25"));
        checkoutService.processOrder(200.0, new PayPalStrategy("shivam@example.com", "secret"));

        // 8. Observer
        System.out.println("\n--- 8. Observer Pattern ---");
        System.out.println("Publishing OrderPlacedEvent...");
        eventPublisher.publishEvent(new OrderPlacedEvent(this, "ORD-1001"));

        // 9. Template Method
        System.out.println("\n--- 9. Template Method Pattern ---");
        System.out.println(">> Online Order:");
        OrderProcessor onlineOrder = new OnlineOrderProcessor();
        onlineOrder.processOrder(true);

        System.out.println("\n>> Store Order:");
        OrderProcessor storeOrder = new StoreOrderProcessor();
        storeOrder.processOrder(false);

        // 10. Abstract Factory
        System.out.println("\n--- 10. Abstract Factory Pattern ---");
        UIFactory lightFactory = new LightThemeFactory();
        lightFactory.createButton().paint();
        lightFactory.createCheckbox().paint();

        UIFactory darkFactory = new DarkThemeFactory();
        darkFactory.createButton().paint();
        darkFactory.createCheckbox().paint();

        // 11. Prototype
        System.out.println("\n--- 11. Prototype Pattern ---");
        ShapeCache.loadCache();
        Shape clonedShape1 = ShapeCache.getShape("1");
        System.out.println("Shape : " + clonedShape1.getType());
        clonedShape1.draw();

        Shape clonedShape2 = ShapeCache.getShape("2");
        System.out.println("Shape : " + clonedShape2.getType());
        clonedShape2.draw();

        // 12. Proxy
        System.out.println("\n--- 12. Proxy Pattern ---");
        Database db = new DatabaseProxy("my_secure_db", "USER");
        db.connect();

        Database adminDb = new DatabaseProxy("my_secure_db", "ADMIN");
        adminDb.connect();

        // 13. Composite
        System.out.println("\n--- 13. Composite Pattern ---");
        Developer dev1 = new Developer(101, "Alice", "Pro Developer");
        Developer dev2 = new Developer(102, "Bob", "Pro Developer");
        Manager man1 = new Manager(201, "Charlie", "Project Manager");

        Department engineering = new Department("Engineering");
        engineering.addEmployee(dev1);
        engineering.addEmployee(dev2);

        Department management = new Department("Management");
        management.addEmployee(man1);

        Department headOffice = new Department("Head Office");
        headOffice.addEmployee(engineering);
        headOffice.addEmployee(management);

        headOffice.showDetails();

        // 14. Command
        System.out.println("\n--- 14. Command Pattern ---");
        RemoteControl remote = new RemoteControl();
        Light light = new Light();

        remote.setCommand(new LightOnCommand(light));
        remote.pressButton();

        remote.setCommand(new LightOffCommand(light));
        remote.pressButton();

        // 15. Chain of Responsibility
        System.out.println("\n--- 15. Chain of Responsibility Pattern ---");
        SupportHandler level1 = new Level1SupportHandler(SupportHandler.LEVEL_ONE);
        SupportHandler level2 = new Level2SupportHandler(SupportHandler.LEVEL_TWO);

        level1.setNextHandler(level2);

        level1.receiveRequest(SupportHandler.LEVEL_ONE, "Password Reset");
        level1.receiveRequest(SupportHandler.LEVEL_TWO, "System Crash");

        // 16. State
        System.out.println("\n--- 16. State Pattern ---");
        OrderContext orderContext = new OrderContext();
        orderContext.printStatus();

        orderContext.nextState();
        orderContext.printStatus();

        orderContext.nextState();
        orderContext.printStatus();

        orderContext.nextState(); // Already shipped

        System.out.println("\n==========================================");
        System.out.println("       DESIGN PATTERNS DEMO END           ");
        System.out.println("==========================================");
    }
}
