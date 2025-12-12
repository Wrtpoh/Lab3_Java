package ru.chernova.animals;

import java.util.Random;

public class Parrot extends Bird {
    private String text;
    private Random rand = new Random();

    public Parrot(String text) {
        super("Попугай");
        this.text = text;
    }

    @Override
    public void sing() {
        int n = rand.nextInt(text.length() + 1);
        System.out.println(text.substring(0,n));
    }
}
