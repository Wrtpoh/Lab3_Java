package ru.chernova.animals;

import java.util.Random;

public class Cuckoo extends Bird {

    private Random rand = new Random();

    public Cuckoo() {
        super("Кукушка");
    }

    @Override
    public void sing() {
        int times = rand.nextInt(10) + 1;
        for (int i=0; i < times; i++) {
            System.out.print("ку-ку ");
        }
        System.out.println();
    }
}
