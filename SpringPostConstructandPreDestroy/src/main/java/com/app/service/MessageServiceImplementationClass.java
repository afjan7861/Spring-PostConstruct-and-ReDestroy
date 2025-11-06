package com.app.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class MessageServiceImplementationClass implements MessageService {

   private String message;

   @PostConstruct
   public void init()
   {
       message="Hello......Arun";
       System.out.println("Initialization Message....."+message);
   }


    @Override
    public String getMessage() {
        return message;
    }

    @PreDestroy

    public void cleanup()
    {
        System.out.println("Cleaning up.....Resources");
    }
}
