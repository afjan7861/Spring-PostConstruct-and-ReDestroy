package com.app;

import com.app.config.AppConfiguration;
import com.app.service.MessageService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfiguration.class);

        MessageService messageService=context.getBean(MessageService.class);

        System.out.println(messageService.getMessage());

        context.close();
    }
}
