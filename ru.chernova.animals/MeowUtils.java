package ru.chernova.animals;

public class MeowUtils {
    public static void makeAllMeow(Meowable... animals) {
        for (Meowable a : animals) {
            a.meow();
        }
    }
}
