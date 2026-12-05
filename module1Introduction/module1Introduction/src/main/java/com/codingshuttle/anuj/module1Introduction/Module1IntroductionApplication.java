package com.codingshuttle.anuj.module1Introduction;

import com.codingshuttle.anuj.module1Introduction.impl.EmailNotificationService;
import com.codingshuttle.anuj.module1Introduction.impl.SmsNotificationService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

    final PaymentService paymentService1;
    final PaymentService paymentService2;
    final NotificationService notificationService;

    @Autowired
    public Module1IntroductionApplication(PaymentService paymentService1, PaymentService paymentService2, /*@Qualifier("sms")*/ NotificationService notificationService) {
        this.paymentService1 = paymentService1;
        this.paymentService2 = paymentService2;
        this.notificationService = notificationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Module1IntroductionApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {
        paymentService1.pay();
        paymentService2.pay();

        System.out.println(paymentService1.hashCode());
        System.out.println(paymentService2.hashCode());

        notificationService.send("Hello");

    }

    @PostConstruct
    public void afterInit() {
        System.out.println("bean created");
    }

    @PreDestroy
    public void beforeDestroy() {
        System.out.println("destroy");
    }
}
