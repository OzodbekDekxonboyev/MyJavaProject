package demo.uz;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringConfigSmokeCheck {

    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml")) {
            context.getBean("mainController");
            context.getBean("bookService");
            System.out.println("Spring context loaded successfully");
        }
    }
}