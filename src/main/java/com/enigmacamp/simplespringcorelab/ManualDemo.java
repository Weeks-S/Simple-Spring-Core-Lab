package com.enigmacamp.simplespringcorelab;

public class ManualDemo {
    public static void main(String[] args) {
        Barista barista = new Barista(new Coffee());
        barista.serveDrink();
    }

    static class Barista {
        private final Drink drink;

        public Barista(Drink drink) {
            this.drink = drink;
        }

        public void serveDrink() {
            drink.makeDrink();
            System.out.println("Serving " + drink.getClass().getSimpleName());
        }
    }

    static class Coffee implements Drink {
        @Override
        public void makeDrink() {
            System.out.println("Making Coffee...");
        }
    }

    static class Tea implements Drink {
        @Override
        public void makeDrink() {
            System.out.println("Making Tea...");
        }
    }
}
