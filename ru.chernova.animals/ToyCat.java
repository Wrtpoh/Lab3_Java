package ru.chernova.animals;

public class ToyCat implements Meowable {
    private String id;

    public ToyCat(String id) {
        this.id = id;
    }

    @Override
    public void meow() {
        System.out.println("Игрушка " + ": мяу-мяу (электронно)");
    }

    @Override
    public String toString() {
        return "Игрушечный кот #" + id;
    }
}
