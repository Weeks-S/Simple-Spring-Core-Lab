package com.enigmacamp.simplespringcorelab;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Qualifier("tea")
//@Component
//@Profile("tea")
//@Primary //Untuk Default Bean
class TeaIoC implements Drink {
    @Override
    public void makeDrink() {
        System.out.println("Making Tea...");
    }
}

//@Qualifier("coffee")
//@Component
//@Profile("coffee")
class CoffeeIoC implements Drink {
    @Override
    public void makeDrink() {
        System.out.println("Making Coffee...");
    }
}

class Cappuccino implements Drink {
    @Override
    public void makeDrink() {
        System.out.println("Using XML : Making Cappuccino...");
    }
}

@Service
class BaristaIoc{
    private final Drink drink;

    public BaristaIoc(/*@Qualifier("coffee")*/ Drink drink) {
        this.drink = drink;
    }

    public void serveDrink(){
        drink.makeDrink();
        System.out.println("Serving drink...");
    }
}

class BaristaXML {
    public final Drink drink;
    public BaristaXML(Drink drink) {
        this.drink = drink;
    }
    public void serveDrink(){
        drink.makeDrink();
        System.out.println("Serving drink...");
    }
}

@SpringBootApplication
@ImportResource("classpath:applicationContext.xml")
public class IoCDemo implements CommandLineRunner {

//    private final BaristaIoc barista;
//    public IoCDemo(BaristaIoc barista) {
//        this.barista = barista;
//    }

    //Using XML
    ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
    BaristaXML baristaXML = context.getBean(BaristaXML.class);

    //Using ImportResource
    private final BaristaXML secBaristaXML;

    public IoCDemo(BaristaXML secBaristaXML) {
        this.secBaristaXML = secBaristaXML;
    }

    @Override
    public void run(String... args) {
//        barista.serveDrink();
        secBaristaXML.serveDrink();
    }

    public static void main(String[] args) {
        SpringApplication.run(IoCDemo.class, args);
    }
}
