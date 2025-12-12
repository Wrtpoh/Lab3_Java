package ru.chernova.main;

public class Utils {
    public static double powStrings(String xStr, String yStr) {
        int x = Integer.parseInt(xStr);
        int y = Integer.parseInt(yStr);
        return Math.pow(x, y);
    }
}
